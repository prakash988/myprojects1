/**
 * Financial Approval Email Configuration Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 29.09.2022
 */
Ext.define('PSAFS.view.admin.email.emailTemplateConfiguration.browse.EmailTemplateConfigurationBrowseTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsEmailTemplateConfigurationBrowseTabController',

    requires: [
        'BC.utils.BehaviorUtils',
        'PSAFS.modelGen.admin.email.EmailTemplateConfigurationBrowseViewOTOModel',
        'PSAFS.view.admin.email.emailTemplateConfiguration.detail.EmailTemplateConfigurationDialog'
    ],

    onRefresh: function (){
        this.getStore('gridStore').reload();
    },

    onItemdblclick: function (){
        this.onDetailClick();
    },

    onDetailClick: function (){
        const me = this,
            vm = me.getViewModel();
        this.onOpenDetail(vm.get('selectedRecord.emailTemplateConfigurationId'));
    },

    onOpenDetail: function (id, mode = BC.utils.BehaviorUtils.modes.view){
        const me = this,
            v = me.getView();
        let dlg = v.add({
            xtype: 'psafsEmailTemplateConfigurationDialog',
            viewModel: {
                data: {
                    emailTemplateConfigurationId: id,
                    dialogMode: mode,
                }
            },
        });
        dlg.on('datachanged', me.onRefresh, me);
        dlg.show();
    },

    onNewClick: function (){
        const me = this,
            vm = me.getViewModel();
        this.onOpenDetail(vm.get('selectedRecord.emailTemplateConfigurationId'), BC.utils.BehaviorUtils.modes.create);
    },

    /**
     *
     * @param {BC.data.GridStore} store
     * @param {BC.modelGen.request.RequestResponseOTOModel} data
     */
    onGridStoreResponseData: function (store, data) {
        const m = PSAFS.modelGen.admin.email.EmailTemplateConfigurationBrowseViewOTOModel.metadata;

        /** @type {PSAFS.admin.email.EmailTemplateConfigurationBrowseViewOTO} */
        const d = data.data;

        this.getViewModel().set(m.emailTemplateConfigurationCreationPermissionLevel.name, d.emailTemplateConfigurationCreationPermissionLevel);

    },
});