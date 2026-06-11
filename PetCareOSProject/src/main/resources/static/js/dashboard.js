// Active system runtime pointer mapping object arrays
let activeTimers = {};

async function refreshRRMatrices() {
    await renderBillingQueue();
    await renderDaycareQueue();
}

async function renderBillingQueue() {
    const box = document.getElementById('billingQueueBox');
    try {
        const list = await PetCareAPI.getBillingQueue();
        box.innerHTML = list.length === 0 ? '<p class="text-slate-400 text-xs py-4 text-center">Billing data queue cleared.</p>' : '';
        list.forEach((item, index) => {
            // Processing head elements differently representing CPU scheduling matrix
            let isHead = index === 0;
            box.innerHTML += `
                <div class="p-4 border rounded-xl flex items-center justify-between shadow-sm ${isHead ? 'bg-emerald-50 border-emerald-300' : 'bg-slate-50'}">
                    <div>
                        <h4 class="font-bold text-slate-800 text-sm">${item.petName} <span class="text-xs font-normal text-slate-500">(Owner: ${item.ownerName})</span></h4>
                        <p class="text-xs text-slate-500 mt-1">Pending Balance Vector: <span class="font-bold text-emerald-600">$${item.amount}</span></p>
                    </div>
                    <div class="flex items-center gap-2">
                        <button onclick="payBill(${item.id})" class="bg-emerald-600 text-white font-semibold text-xs px-3 py-1.5 rounded-lg hover:bg-emerald-700 transition">Paid</button>
                        <button onclick="deferBill(${item.id})" class="bg-slate-200 text-slate-700 font-semibold text-xs px-3 py-1.5 rounded-lg hover:bg-slate-300 transition"><i class="fa-solid fa-rotate-right"></i> Defer (RR Preempt)</button>
                    </div>
                </div>
            `;
        });
    } catch(e) { console.error(e); }
}

async function renderDaycareQueue() {
    const box = document.getElementById('daycareQueueBox');
    try {
        const list = await PetCareAPI.getDaycareQueue();
        box.innerHTML = list.length === 0 ? '<p class="text-slate-400 text-xs py-4 text-center">Daycare register stack empty.</p>' : '';
        list.forEach((item, index) => {
            let isRunning = item.status === 'PLAYING';
            let controlElement = '';
            
            if (!isRunning) {
                // If it is top of execution queue loop
                let btnLabel = index === 0 ? 'Initialize Slices' : 'Force Context Switch';
                controlElement = `<button onclick="startPlay(${item.id})" class="bg-purple-600 text-white font-semibold text-xs px-3 py-1.5 rounded-lg hover:bg-purple-700 transition">${btnLabel}</button>`;
            } else {
                controlElement = `
                    <div class="flex flex-col items-end gap-1.5">
                        <div class="text-xs font-mono font-bold text-purple-700 bg-purple-100 px-2 py-0.5 rounded-md timer-running">
                            Quantum Remaining: <span id="timer-val-${item.id}">10</span>s
                        </div>
                        <div class="flex gap-1">
                            <button onclick="terminatePlay(${item.id})" class="bg-emerald-600 text-white font-bold text-[10px] px-2 py-1 rounded hover:bg-emerald-700 transition">Finish</button>
                            <button onclick="preemptPlay(${item.id})" class="bg-amber-500 text-white font-bold text-[10px] px-2 py-1 rounded hover:bg-amber-600 transition">Interrupt</button>
                        </div>
                    </div>
                `;
                // Fire live runtime threads if not already ticking down in browser cache registers
                triggerUIThreadCountdown(item.id);
            }

            box.innerHTML += `
                <div class="p-4 border rounded-xl flex items-center justify-between shadow-sm ${isRunning ? 'bg-purple-50/70 border-purple-300 glow-processing' : 'bg-slate-50'}">
                    <div>
                        <div class="flex items-center gap-2">
                            <h4 class="font-bold text-slate-800 text-sm">${item.petName}</h4>
                            <span class="text-[10px] font-mono border px-2 py-0.2 rounded-full ${isRunning ? 'bg-purple-100 text-purple-800 border-purple-200' : 'bg-slate-200 text-slate-600'}">${item.status}</span>
                        </div>
                        <p class="text-xs text-slate-500 mt-1">Owner Node: ${item.ownerName}</p>
                    </div>
                    <div>${controlElement}</div>
                </div>
            `;
        });
    } catch(e) { console.error(e); }
}

function triggerUIThreadCountdown(id) {
    if (activeTimers[id]) return; // Thread active check
    let count = 10;
    activeTimers[id] = setInterval(async () => {
        count--;
        const el = document.getElementById(`timer-val-${id}`);
        if (el) el.innerText = count;
        
        if (count <= 0) {
            clearInterval(activeTimers[id]);
            delete activeTimers[id];
            alert(`Time Quantum Expired! Context Switching Pet Process ID #${id} to the end of the Ready Queue.`);
            await PetCareAPI.triggerQuantumInterrupt(id);
            refreshRRMatrices();
        }
    }, 1000);
}

// Event Actions Bridge Connectors
async function payBill(id) { await PetCareAPI.markBillPaid(id); refreshRRMatrices(); }
async function deferBill(id) { await PetCareAPI.rotateBillingQueue(id); refreshRRMatrices(); }

async function startPlay(id) { await PetCareAPI.startDaycarePlay(id); refreshRRMatrices(); }
async function terminatePlay(id) { 
    if (activeTimers[id]) { clearInterval(activeTimers[id]); delete activeTimers[id]; }
    await PetCareAPI.terminateDaycareTask(id); 
    refreshRRMatrices(); 
}
async function preemptPlay(id) {
    if (activeTimers[id]) { clearInterval(activeTimers[id]); delete activeTimers[id]; }
    await PetCareAPI.triggerQuantumInterrupt(id); 
    refreshRRMatrices(); 
}

window.onload = refreshRRMatrices;