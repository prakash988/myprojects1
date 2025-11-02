/**
 * Scoring Group Discounts SubTab Controller
 *
 * @author ilja.meleskevic
 * @since 17/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsScoringGroupDiscountsSubTabController',

    requires: [
        'BC.component.grid.FilterNumberField',
        'BC.utils.ComponentConstants',
        'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
        'PSAFS.modelGen.protocol.scoring.ScoringGroupCarModelBrowseViewOTOModel'
    ],

    uses: [
        'BC.utils.NumberUtils'
    ],

    onRefresh: function () {
        this.getViewModel().getStore('gridStore').reload();
    },

    /**
     * @param {BC.data.GridStore} store
     * @param {BC.modelGen.request.RequestResponseOTOModel} data
     */
    onGridStoreResponseData: function (store, data) {
        const me = this,
            v = me.getView(),
            vm = me.getViewModel(),
            /** @type {PSAFS.protocol.scoring.ScoringGroupCarModelBrowseViewOTO} */
            d = data.data;

        vm.set(
            PSAFS.modelGen.protocol.scoring.ScoringGroupCarModelBrowseViewOTOModel.metadata.scoringGroupCarModelListExportPermissionLevel.name,
            d.scoringGroupCarModelListExportPermissionLevel
        );
        vm.set('maximalReferenceDate', d.maximalReferenceDate);
        vm.set('minimalReferenceDate', d.minimalReferenceDate);
        vm.set('referenceDate', d.referenceDate);

        d.data = me.processDiscountValueMap(d.data);
    },

    /**
     * To copy existing data from gridStore & add defaultDiscountValueMap items to gridStore data object
     * @param {Object} storeData: gridStore data
     */
    processDiscountValueMap: function (storeData) {
        const updatedData = [];
        //to get records from gridStore
        storeData.forEach((record)=> {
            const updatedRecord = {};
            const keys = Object.keys(record);
            // to copy each record to new data object and add defaultDiscountValueMap items
            keys.forEach((key) =>{
                //to add defaultDiscountValueMap items to new data object
                if(Ext.isObject(record[key])) {
                    const discountValueMap = (record[key]);
                    const mapKeys = Object.keys(discountValueMap);
                    mapKeys.forEach((item) =>{
                        updatedRecord[item] = discountValueMap[item]
                    })
                    //to copy existing  data to new data object
                } else {
                    updatedRecord[key] = record[key]
                }
        })
            updatedData.push(updatedRecord);
        })
       return updatedData;
    },

    /**
     * To get grid configuration for dynamic columns
     * @param cmp
     * @param modifiedColumns
     * @param {PSAFS.protocol.scoring.ScoringGroupCarModelGridConfigurationOTO} modificationConfig
     */
    beforeScoringGroupSubTabGridReconfigure: function (cmp, modifiedColumns, modificationConfig) {
          const  fieldDefinitionList = modificationConfig.fieldDefinitionList;

        for (let i = 0; i < fieldDefinitionList.length; i++) {
            const newColumn = {
                text: fieldDefinitionList[i].displayName,
                tooltip: fieldDefinitionList[i].displayName,
                width: 150,
                cellTooltip: true,
                dataIndex: fieldDefinitionList[i].systemName,
                align: 'center',
                renderer: BC.utils.NumberUtils.renderer(BC.utils.NumberUtils.formats.DECIMAL_PERCENT),
                filter: {
                    xtype: 'bcFilterNumberField',
                    filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
                    dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
                },

            };
            modifiedColumns.push(newColumn);
        }
    },

    /**
     * @param {Ext.form.field.Date} field
     */
    onReferenceDateSelect: function (field) {
        const me = this,
            vm =   me.getViewModel();
        if (!field.isValid()) {
            return;
        }
        if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
            const selectedDate = field.getValue();
            vm.set('referenceDate', selectedDate);
            vm.getStore('gridStore').proxy.extraParams.referenceDate = selectedDate;
            me.onRefresh();
        }
    },
});