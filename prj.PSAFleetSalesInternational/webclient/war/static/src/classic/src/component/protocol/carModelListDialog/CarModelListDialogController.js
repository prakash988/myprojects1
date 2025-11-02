/**
 * Car Model List Dialog Controller
 *
 * @author bretislav.kindl
 * @since 21.02.2022
 */
Ext.define('PSAFS.component.protocol.carModelListDialog.CarModelListDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsCarModelListDialogController',

    requires: [
        'BC.utils.CommonUtils',
        'PSAFS.modelGen.admin.CarModelSetDetailOTOModel',
        'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel'
    ],

    onRefresh: function(){
        var me = this,
            vm = me.getViewModel(),
            v = me.getView(),
            url = vm.get('urlPrefix') + '/getAvailableCarModelDetail.json',
            params = {
                protocolId: vm.get('protocolId'),
                transactionId: vm.get('transactionId')
            };

        v.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: url,
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(params),
            })
            .then(function (result) {
                /**
                 * @type{PSAFS.protocol.condition.AvailableProtocolBaseConditionCarModelDetailOTO} data
                 */
                var data = result.data;
                if (result.success && data) {

                    BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
                        var carModelList = {};

                        // vm.set('carModelSetDetailData', data);

                        carModelList.data = data.availableProtocolBaseConditionCarModelList;
                        carModelList.totalCount = data.availableProtocolBaseConditionCarModelList.length;

                        vm.getStore('gridStore').getProxy().setData(carModelList);
                        vm.getStore('gridStore').load();

                        vm.notify();
                    });
                }
            }).always(v.setLoading.bind(v, false))
            .done();
    },

    onCloseButton: function (){
        this.getView().destroy();
    },

    carModelStoreDatachanged: function (store) {
        var me = this,
            vm = me.getViewModel(),
            storeItems = store.data.items,
            carModelIdList = [];

        for (var i = 0; i < storeItems.length; i++) {
            carModelIdList.push(storeItems[i].getId());
        }

        vm.set('carModelListLength', store.totalCount);
        vm.set('carModelIdList', carModelIdList);
        vm.set('isCarModelSetChanged', true);
    },

    // onColumnClick: function (table,td,cellIndex,record){
    //     if(cellIndex === 1){
    //         const selectedName = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.selected.name;
    //         record.set(selectedName,!record.get(selectedName));
    //     }
    // },

    onOkButton: function () {
        const me = this,
            v = me.getView(),
            vm = me.getViewModel(),
            url = vm.get('urlPrefix') + '/addCarModelList.json';

        let params = {
                protocolId: vm.get('protocolId'),
                transactionId: vm.get('transactionId')
        },
            protocolBaseConditionCarModelIdList = [];

        vm.getStore('gridStore').getData().items.forEach((item)=>{
            if(item.get(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.selected.name)){
                protocolBaseConditionCarModelIdList.push(item.get(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.id.name));
            }
        });

        params.protocolBaseConditionCarModelIdList = protocolBaseConditionCarModelIdList;

        v.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: url,
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(params),
            })
            .then(function (result) {
                if (result.success) {
                    v.fireEvent('datachanged');
                    me.onCloseButton();
                }
            }).always(v.setLoading.bind(v, false))
            .done();
    },

    onSelectAllButton: function (){
        const me = this,
            vm = me.getViewModel(),
            store = vm.getStore('gridStore');
        store.getData().items.forEach((item)=>{
           item.set(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.selected.name, true);
        });
    },

    onSelectNoneButton: function (){
        const me = this,
            vm = me.getViewModel(),
            store = vm.getStore('gridStore');
        store.getData().items.forEach((item)=>{
            item.set(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.selected.name, false);
        });
    },

    onInvertButton: function (){
        const me = this,
            vm = me.getViewModel(),
            store = vm.getStore('gridStore');
        store.getData().items.forEach((item)=>{
            item.set(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.selected.name, !item.get(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.selected.name));
        });
    }
});