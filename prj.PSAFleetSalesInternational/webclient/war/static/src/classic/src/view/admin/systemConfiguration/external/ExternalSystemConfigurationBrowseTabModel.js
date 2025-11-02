/**
 * External System Configuration Browse Tab ViewModel
 *
 * @author mariia.myhulia
 * @since 11.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.external.ExternalSystemConfigurationBrowseTabModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsExternalSystemConfigurationBrowseTabModel',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    data: {
        marketId: null
    }
});