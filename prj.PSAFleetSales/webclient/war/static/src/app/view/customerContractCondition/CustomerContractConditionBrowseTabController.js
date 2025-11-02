/**
 * CustomerContractCondition BrowseTab Controller
 *
 * @author User
 * @since 30-08-2019
 */
Ext.define('PSAFS.view.customerContractCondition.CustomerContractConditionBrowseTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsCustomerContractConditionBrowseTabController',

    requires: [
        'BC.utils.LinkUtils',
        'BC.utils.ResourceUtils'
    ],

    onRefresh: function () {
        this.getViewModel().getStore('gridStore').reload();
    },

    documentColumnRenderer: function (value, metaData, record) {
        var me = this,
            data = record.getData();

        if (Ext.isEmpty(value) || Ext.isEmpty(data.documentId)) {
            return '';
        }
        else {
            return BC.utils.LinkUtils.generateLink(value, function () {
                BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia", {
                    docId: data.documentId
                }, true, null, { mandantContext: me.getViewModel().get('mandantContext') });
            });
        }
    }
});