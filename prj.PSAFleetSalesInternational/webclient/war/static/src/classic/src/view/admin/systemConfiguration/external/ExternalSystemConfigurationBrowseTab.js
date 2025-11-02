/**
 * External System Configuration Browse Tab
 *
 * @author mariia.myhulia
 * @since 11.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.external.ExternalSystemConfigurationBrowseTab', {
    extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsExternalSystemConfigurationBrowseTab',

    requires: [
        'PSAFS.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid',
        'PSAFS.view.admin.systemConfiguration.external.ExternalSystemConfigurationBrowseTabModel'
    ],


    viewModel: {
        type: 'psafsExternalSystemConfigurationBrowseTabModel'
    },

    title: PSAFS.i18n.text.view.admin.systemConfiguration.browse.ExternalSystemConfigurationBrowseTab.TITLE,

    listeners: {
        refresh: function () {
            this.down('psafsExternalSystemConfigurationGrid').lookupController().onRefresh();
        },
    },

    items: [
        {
            xtype: 'psafsExternalSystemConfigurationGrid',
        }
    ]
});