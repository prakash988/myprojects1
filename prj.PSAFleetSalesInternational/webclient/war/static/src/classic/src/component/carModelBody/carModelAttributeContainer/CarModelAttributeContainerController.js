/**
 * Car Model Attribute Container Controller
 *
 * @author bretislav.kindl
 * @since 25.01.2023
 */
Ext.define('PSAFS.component.carModelBody.carModelAttributeContainer.CarModelAttributeContainerController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsCarModelAttributeContainerController',

    onAttributeAssignmentTypeSelect: function (c, newVal) {
        let v = this.getView(),
            vm = this.getViewModel(),
            val = Ext.isObject(newVal) ? newVal.id : null;

        if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
            vm.getStore('selectedStore').removeAll();
            v.removeCls('highlight-background-psa');
            v.addCls('highlight-background-neutral');
        } else {
            v.removeCls('highlight-background-neutral');
            v.addCls('highlight-background-psa');
        }
    },

    /**
     *
     * @param {PSAFS.admin.CarModelAttributeOTO} value
     */
    setValue: function (value) {
        const me = this,
            vm = me.getViewModel();
        vm.set('carModelData', value);
        if (Ext.isEmpty(value)) {
            me.cleanStores();
        } else {
            vm.getStore('selectedStore').loadRawData(value.valueList);
        }
    },

    onShowSearch: function (multiSelector){
        const me = this,
            vm = me.getViewModel();
        multiSelector.onShowSearch.call(multiSelector);
        vm.getStore('availableStore').reload();
    },

    onMultiSelectorStoreChange: function (store){
        const me = this,
            vm = me.getViewModel();
        let newValueList = [];
        if(!Ext.isEmpty(vm.get('carModelData'))){
            store.getData().items.forEach((item)=> {
                if(Ext.isObject(item)){
                    newValueList.push(item.getId());
                }
            })
            vm.set('carModelData.valueList', newValueList);
        }
    },

    cleanStores: function (){
        const me = this,
            vm = me.getViewModel();
        if(vm.getStore('availableStore')){
            vm.getStore('availableStore').removeAll();
        }
        if(vm.getStore('selectedStore')){
            vm.getStore('selectedStore').removeAll();
        }
    }
});