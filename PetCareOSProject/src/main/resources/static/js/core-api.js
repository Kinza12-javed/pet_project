const BASE_URL = "/api";

const PetCareAPI = {
    // 1. Registration & Routing
    async registerPet(petName, ownerName, selectedServices) {
        const response = await fetch(`${BASE_URL}/registrations`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ petName, ownerName, selectedServices })
        });
        return response.json();
    },
    async getRegistrationQueue() {
        const response = await fetch(`${BASE_URL}/registrations`);
        return response.json();
    },
    async getRecentRegistrations() {
        const response = await fetch(`${BASE_URL}/registrations/recent`);
        return response.json();
    },
    async deleteRegistration(id) {
        await fetch(`${BASE_URL}/registrations/${id}`, { method: 'DELETE' });
    },

    // 2. Grooming
    async addGroomingTask(petName, selectedServices) {
        const response = await fetch(`${BASE_URL}/grooming`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ petName, selectedServices })
        });
        return response.json();
    },
    async getGroomingPending() {
        const response = await fetch(`${BASE_URL}/grooming/pending`);
        return response.json();
    },
    async getGroomingCompleted() {
        const response = await fetch(`${BASE_URL}/grooming/completed`);
        return response.json();
    },
    async startGrooming(id) {
        const response = await fetch(`${BASE_URL}/grooming/start/${id}`, { method: 'PUT' });
        return response.json();
    },
    async completeGrooming(id) {
        const response = await fetch(`${BASE_URL}/grooming/complete/${id}`, { method: 'PUT' });
        return response.json();
    },

    // 3. Veterinary
    async checkInVet(petName, ownerName, taskType, checkInType) {
        const response = await fetch(`${BASE_URL}/veterinary`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ petName, ownerName, taskType, checkInType })
        });
        return response.json();
    },
    async getVetQueue(type) {
        const response = await fetch(`${BASE_URL}/veterinary/${type}`);
        return response.json();
    },
    async updateVetStatus(id, status) {
        const response = await fetch(`${BASE_URL}/veterinary/${id}/status?status=${status}`, { method: 'PUT' });
        return response.json();
    },

    // 4. Billing & Daycare (Round Robin)
    async getBillingQueue() {
        const response = await fetch(`${BASE_URL}/billing`);
        return response.json();
    },
    async addBillingTask(petName, ownerName, amount, burstTime) {
        const response = await fetch(`${BASE_URL}/billing`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ petName, ownerName, amount: parseFloat(amount), burstTime: parseInt(burstTime) })
        });
        return response.json();
    },
    async markBillPaid(id) {
        const response = await fetch(`${BASE_URL}/billing/${id}/paid`, { method: 'PUT' });
        return response.json();
    },
    async rotateBillingQueue(id, remainingTime) {
        const response = await fetch(`${BASE_URL}/billing/${id}/incomplete?remainingTime=${remainingTime}`, { method: 'PUT' });
        return response.json();
    },
    async getDaycareQueue() {
        const response = await fetch(`${BASE_URL}/daycare`);
        return response.json();
    },
    async addDaycareTask(petName, ownerName, burstTime) {
        const response = await fetch(`${BASE_URL}/daycare`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ petName, ownerName, burstTime: parseInt(burstTime) })
        });
        return response.json();
    },
    async startDaycarePlay(id) {
        const response = await fetch(`${BASE_URL}/daycare/${id}/start`, { method: 'PUT' });
        return response.json();
    },
    async triggerQuantumInterrupt(id, remainingTime) {
        const response = await fetch(`${BASE_URL}/daycare/${id}/more?remainingTime=${remainingTime}`, { method: 'PUT' });
        return response.json();
    },
    async terminateDaycareTask(id) {
        const response = await fetch(`${BASE_URL}/daycare/${id}/finish`, { method: 'PUT' });
        return response.json();
    }
};