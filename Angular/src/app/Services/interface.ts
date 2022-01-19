export interface Users {
    id: string;
    name: string;
    userName: string;
    companyName: string;
    companyId: string;
    emailId: string;
    phoneNumber: string;
    // password:string;
    role: string;
}

export interface ScopeUserData {
    id: string
    userId: string
    companyId: string
    year: string
    dataset: string
    stationaryCombustion: {
        facilityId: string
        customEF: string
        fuel: string
        amtFuel: string
        units: string
        co2: string
        ch4: string
        n2o: string
        co2e: string
        biofuelCo2: string
        efCo2e: string
    }
    mobileCombustion: {
        description: string
        facilityId: string
        actType: string
        fuelSource: string
        vehicleType: string
        actAmt: string
        unit: string
        co2: string
        ch4: string
        n2o: string
        co2e: string
        biofuelCo2: string
        efCo2e: string
    }
    refrigerants: {
        facilityId: string
        typeACandRefEquip: string
        refUsed: string
        refInvtryBgnYear: string
        refInvtryEndYear: string
        refPurchased: string
        refReturnedByUsers: string
        refReturnedRecycling: string
        refChargedEquipment: string
        refDelivered: string
        refReturnedProducers: string
        refSentRecycling: string
        refSentDestruction: string
        co2Equivalent: string
        nameplateCap: string
        particalCharge: string
        fullCharge: string
        refChargedEquipmentZ: string
    }
    purchasedElectricity: {
        facilityId: string
        amtElecConsumption: string
        units: string
        calcAppr: string
        typeEF: string
        customEF: string
        co2: string
        ch4: string
        n2o: string
        co2e: string
        efCo2e: string
    }
    transportation: {
        description: string
        category: string
        efDataset: string
        modeTransport: string
        activityType: string
        vehicleType: string
        amtActType: string
        unit: string
        co2: string
        ch4: string
        n2o: string
        co2e: string
        biofuelCo2: string
        efCo2e: string
    }
    status: string
}