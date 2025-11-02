Ext.define('HDSM.view.dashboard.PenetrationsRatePortletDataItemWithNameOTOModel', {
    extend: 'Ext.data.Model',
    requires: [ 'BC.utils.RecordUtils' ],

    /**
     * @typedef {Object} HDSM.penetrationsRate.PenetrationsRatePortletDataItemWithName
     * @property {BC.LocalizedEnumOTO|String} columnType (PenetrationsRateColumnTyp)
     * @property {String} value
     * @property {String} rowName
     */

    statics: {
        metadata: {
            columnType: { dataType: 'BCnPenetrationsRateColumnTyp', name: 'columnType' },
            value: { dataType: 'String', name: 'value' },
            rowName: { dataType: 'String', name: 'rowName' },
            backgroundColor: { dataType: 'String', name: 'rowName' }
        }
    },

    fields: BC.utils.RecordUtils.convertFieldsToRecord({
        columnType: { dataType: 'BCnPenetrationsRateColumnTyp', name: 'columnType' },
        value: { dataType: 'String', name: 'value' },
        rowName: { dataType: 'String', name: 'rowName' },
        backgroundColor: { dataType: 'String', name: 'rowName' }
    })
    // No idProperty for this TO.
});