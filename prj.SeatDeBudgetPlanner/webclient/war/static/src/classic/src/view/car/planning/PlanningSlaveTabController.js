/**
 * Planung Slave Tab Controller
 *
 * @author bretislav.kindl
 * @since 27.09.2021
 */
Ext.define('SDBP.view.car.planning.PlanningSlaveTabController', {
    extend: 'BC.view.panel.SlaveTabController',
    alias: 'controller.sdbpPlanningSlaveTabController',

    requires: [
        'BC.EnumMetadata',
        'BC.utils.ComponentConstants',
        'BC.utils.DateUtils',
        'BC.utils.RecordUtils',
        'BC.utils.RequestUtils',
        'SDBP.modelGen.common.DateValueHistoryITOModel'
    ],

    uses: [
        'SDBP.EnumMetadata'
    ],

    onRefresh: function(){
        var me = this,
            view = me.getView(),
            vm = me.getViewModel(),
            carId = vm.get('carId');

        view.setLoading();


        BC.utils.RequestUtils
            .ajax({
                url: 'car/readPlanningData.json',
                tContext: vm.get('tContext'),
                params: {
                    carId: carId
                }
            })
            .then(function (result) {

                var cPermissionLevel = BC.EnumMetadata.permissionLevel.constants,
                    /**
                     * @type {SDBP.car.CarPlanningDataOTO} data
                     */
                    data = result.data;

                if (result.success && data) {

                    // me.lookupReference('buyBackFormPanel').setValues(data);
                    vm.set('planningData', data);

                    // var buyBackCreditNumberPermission = SDRP.modelGen.car.CarBuyBackDataOTOModel.metadata.viewBuyBackCreditNumberPermissionLevel.name,
                    //     buyBackPricePermission = SDRP.modelGen.car.CarBuyBackDataOTOModel.metadata.viewBuyBackPricePermissionLevel.name,
                    //     buyBackAccountNumberPermission = SDRP.modelGen.car.CarBuyBackDataOTOModel.metadata.viewBuyBackAccountNumberPermissionLevel.name,
                    //     sellingAccountNumberPermission = SDRP.modelGen.car.CarBuyBackDataOTOModel.metadata.viewSellingAccountNumberPermissionLevel.name;
                    //
                    // vm.set(buyBackCreditNumberPermission, data.viewBuyBackCreditNumberPermissionLevel);
                    // vm.set(buyBackPricePermission, data.viewBuyBackPricePermissionLevel);
                    // vm.set(buyBackAccountNumberPermission, data.viewBuyBackAccountNumberPermissionLevel);
                    // vm.set(sellingAccountNumberPermission, data.viewSellingAccountNumberPermissionLevel);
                    //
                    // if (result.data.isBuyBack === false) {
                    //     if (cPermissionLevel.ENABLED.name === data.plannedBuyBackDateModificationPermissionLevel) {
                    //         data.plannedBuyBackDateModificationPermissionLevel = cPermissionLevel.DISABLED.name;
                    //     }
                    // }

                    vm.notify();
                }

                view.setLoading(false);
            })
            .done();
    },

    onPlannedTransshipPointArrivalDateChanged: function (value){
        var me = this,
            view = me.getView(),
            vm = this.getViewModel(),
            /**
             * @type {SDBP.car.CarPlanningDataOTO} buyBackData
             */
            planningData = vm.get('planningData'),
            /**
             * @type{SDBP.car.ChangedCarPlanningDataITO} changedData
             */
            changedData = {};

        changedData.changeTimestamp = planningData.changeTimestamp;
        changedData.carId = planningData.carId;
        changedData.plannedTransshipPointArrivalDateValue = BC.utils.RecordUtils.getByTOMetadata(value,SDBP.modelGen.common.DateValueHistoryITOModel.metadata);
        (changedData.plannedTransshipPointArrivalDateValue.modificationType === SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name)
            ? changedData.plannedTransshipPointArrivalDateValue.value = BC.utils.DateUtils.formatDate(value.value, BC.utils.DateUtils.formats.SERVER)
        : changedData.plannedTransshipPointArrivalDateValue.value = null;


        view.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: 'car/updatePlannedTransshipPointArrivalDateValue.json',
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(changedData)
            })
            .then(function () {
                me.onRefresh();
            })
            .done();
    },

    onCorrectedActualPlannedTransshipPointArrivalDateChanged: function (value){
        var me = this,
            view = me.getView(),
            vm = this.getViewModel(),
            /**
             * @type {SDBP.car.CarPlanningDataOTO} buyBackData
             */
            planningData = vm.get('planningData'),
            /**
             * @type{SDBP.car.ChangedCarPlanningDataITO} changedData
             */
            changedData = {};

        changedData.changeTimestamp = planningData.changeTimestamp;
        changedData.carId = planningData.carId;
        changedData.correctedActualTransshipPointArrivalDateValue = BC.utils.RecordUtils.getByTOMetadata(value,SDBP.modelGen.common.DateValueHistoryITOModel.metadata);

        (changedData.correctedActualTransshipPointArrivalDateValue.modificationType === SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name)
            ? changedData.correctedActualTransshipPointArrivalDateValue.value = BC.utils.DateUtils.formatDate(value.value, BC.utils.DateUtils.formats.SERVER)
            : changedData.correctedActualTransshipPointArrivalDateValue.value = null;

        view.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: 'car/updateCorrectedActualPlannedTransshipPointArrivalDateValue.json',
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(changedData)
            })
            .then(function () {
                me.onRefresh();
            })
            .done();
    },

    onPlannedTransshipPointDepartureDateChanged: function (value){
        var me = this,
            view = me.getView(),
            vm = this.getViewModel(),
            /**
             * @type {SDBP.car.CarPlanningDataOTO} buyBackData
             */
            planningData = vm.get('planningData'),
            /**
             * @type{SDBP.car.ChangedCarPlanningDataITO} changedData
             */
            changedData = {};

        changedData.changeTimestamp = planningData.changeTimestamp;
        changedData.carId = planningData.carId;
        changedData.plannedTransshipPointDepartureDateValue = BC.utils.RecordUtils.getByTOMetadata(value,SDBP.modelGen.common.DateValueHistoryITOModel.metadata);

        (changedData.plannedTransshipPointDepartureDateValue.modificationType === SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name)
            ? changedData.plannedTransshipPointDepartureDateValue.value = BC.utils.DateUtils.formatDate(value.value, BC.utils.DateUtils.formats.SERVER)
            : changedData.plannedTransshipPointDepartureDateValue.value = null;

        view.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: 'car/updatePlannedTransshipPointDepartureDateValue.json',
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(changedData)
            })
            .then(function () {
                me.onRefresh();
            })
            .done();
    },

    onCorrectedActualTransshipPointDepartureDateChanged: function (value) {
        var me = this,
            view = me.getView(),
            vm = this.getViewModel(),
            /**
             * @type {SDBP.car.CarPlanningDataOTO} buyBackData
             */
            planningData = vm.get('planningData'),
            /**
             * @type{SDBP.car.ChangedCarPlanningDataITO} changedData
             */
            changedData = {};

        changedData.changeTimestamp = planningData.changeTimestamp;
        changedData.carId = planningData.carId;
        changedData.correctedActualTransshipPointDepartureDateValue = BC.utils.RecordUtils.getByTOMetadata(value,SDBP.modelGen.common.DateValueHistoryITOModel.metadata);

        (changedData.correctedActualTransshipPointDepartureDateValue.modificationType === SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name)
            ? changedData.correctedActualTransshipPointDepartureDateValue.value = BC.utils.DateUtils.formatDate(value.value, BC.utils.DateUtils.formats.SERVER)
            : changedData.correctedActualTransshipPointDepartureDateValue.value = null;

        view.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: 'car/updateCorrectedActualPlannedTransshipPointDepartureDateValue.json',
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(changedData)
            })
            .then(function () {
                me.onRefresh();
            })
            .done();
    },

    onPlannedStockArrivalDateChanged: function (value){
        var me = this,
            view = me.getView(),
            vm = this.getViewModel(),
            /**
             * @type {SDBP.car.CarPlanningDataOTO} buyBackData
             */
            planningData = vm.get('planningData'),
            /**
             * @type{SDBP.car.ChangedCarPlanningDataITO} changedData
             */
            changedData = {};

        changedData.changeTimestamp = planningData.changeTimestamp;
        changedData.carId = planningData.carId;
        changedData.plannedStockArrivalDateValue = BC.utils.RecordUtils.getByTOMetadata(value,SDBP.modelGen.common.DateValueHistoryITOModel.metadata);

        (changedData.plannedStockArrivalDateValue.modificationType === SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name)
            ? changedData.plannedStockArrivalDateValue.value = BC.utils.DateUtils.formatDate(value.value, BC.utils.DateUtils.formats.SERVER)
            : changedData.plannedStockArrivalDateValue.value = null;

        view.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: 'car/updatePlannedStockArrivalDateValue.json',
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(changedData)
            })
            .then(function () {
                me.onRefresh();
            })
            .done();
    },

    onCorrectedActualStockArrivalDateChanged: function (value){
        var me = this,
            view = me.getView(),
            vm = this.getViewModel(),
            /**
             * @type {SDBP.car.CarPlanningDataOTO} buyBackData
             */
            planningData = vm.get('planningData'),
            /**
             * @type{SDBP.car.ChangedCarPlanningDataITO} changedData
             */
            changedData = {};

        changedData.changeTimestamp = planningData.changeTimestamp;
        changedData.carId = planningData.carId;
        changedData.correctedActualStockArrivalDateValue = BC.utils.RecordUtils.getByTOMetadata(value,SDBP.modelGen.common.DateValueHistoryITOModel.metadata);

        (changedData.correctedActualStockArrivalDateValue.modificationType === SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name)
            ? changedData.correctedActualStockArrivalDateValue.value = BC.utils.DateUtils.formatDate(value.value, BC.utils.DateUtils.formats.SERVER)
            : changedData.correctedActualStockArrivalDateValue.value = null;

        view.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: 'car/updateCorrectedActualStockArrivalDateValue.json',
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(changedData)
            })
            .then(function () {
                me.onRefresh();
            })
            .done();
    },

    onPlannedCustomerDeliveryDateChanged: function (value){
        var me = this,
            view = me.getView(),
            vm = this.getViewModel(),
            /**
             * @type {SDBP.car.CarPlanningDataOTO} buyBackData
             */
            planningData = vm.get('planningData'),
            /**
             * @type{SDBP.car.ChangedCarPlanningDataITO} changedData
             */
            changedData = {};

        changedData.changeTimestamp = planningData.changeTimestamp;
        changedData.carId = planningData.carId;
        changedData.plannedCustomerDeliveryDateValue = BC.utils.RecordUtils.getByTOMetadata(value,SDBP.modelGen.common.DateValueHistoryITOModel.metadata);

        (changedData.plannedCustomerDeliveryDateValue.modificationType === SDBP.EnumMetadata.common.DateValueModificationType.constants.ABSOLUTE.name)
            ? changedData.plannedCustomerDeliveryDateValue.value = BC.utils.DateUtils.formatDate(value.value, BC.utils.DateUtils.formats.SERVER)
            : changedData.plannedCustomerDeliveryDateValue.value = null;

        view.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: 'car/updatePlannedCustomerDeliveryDateValue.json',
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(changedData)
            })
            .then(function () {
                me.onRefresh();
            })
            .done();
    },

    dateRenderer: function (date, dateField) {
        if(Ext.isEmpty(date)){
            return null;
        }

        return BC.utils.DateUtils.formatDate(date, BC.utils.DateUtils.formats.DATE_ONLY);
    },

    onVersionableEditBoxRender: function (cmp) {
        cmp.setBind({
            html: null
        });
    }
});