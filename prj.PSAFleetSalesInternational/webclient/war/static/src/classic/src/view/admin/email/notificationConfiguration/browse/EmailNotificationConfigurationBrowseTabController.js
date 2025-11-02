/**
 * Email Notification Configuration Browse Tab Controller
 *
 * @author ilja.meleskevic
 * @since 16.06.2023
 */
Ext.define('PSAFS.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsEmailNotificationConfigurationBrowseTabController',

    uses: [
        'BC.utils.MessageUtils',
        'PSAFS.modelGen.admin.email.EmailNotificationConfigurationBrowseViewOTOModel'
    ],

    onRefresh: function (){
        this.getStore('gridStore').reload();
    },
    onItemdblclick: function (){
        this.onDetailClick();
    },
    onOpenDetail: function (id, mode = BC.utils.BehaviorUtils.modes.view){
        const me = this,
            v = me.getView();

        let dlg = v.add({
            xtype: 'psafsEmailNotificationConfigurationDialog',
            viewModel: {
                data: {
                    emailNotificationConfigurationId: id,
                    dialogMode: mode,
                }
            },
        });
        dlg.on('datachanged', me.onRefresh, me);
        dlg.show();
    },

    onDetailClick: function () {

        const me = this,
            vm = me.getViewModel();
        this.onOpenDetail(vm.get('selectedRecord.emailNotificationConfigurationId'));
    },

    onNewClick: function (){
        const me = this,
            vm = me.getViewModel();

        this.onOpenDetail(vm.get('selectedRecord.emailNotificationConfigurationId'), BC.utils.BehaviorUtils.modes.create);


    },

    /**
     *
     * @param {BC.data.GridStore} store
     * @param {BC.modelGen.request.RequestResponseOTOModel} data
     */
    onGridStoreResponseData: function (store, data) {
        const m = PSAFS.modelGen.admin.email.EmailNotificationConfigurationBrowseViewOTOModel.metadata;

        /** @type {PSAFS.admin.email.EmailNotificationConfigurationBrowseViewOTO} */
        const d = data.data;

        this.getViewModel().set(m.emailNotificationConfigurationCreationPermissionLevel.name, d.emailNotificationConfigurationCreationPermissionLevel);

    },
});