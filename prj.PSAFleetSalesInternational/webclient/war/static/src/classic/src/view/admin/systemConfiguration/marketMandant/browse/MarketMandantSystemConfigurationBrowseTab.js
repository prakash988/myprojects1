/**
 * Market Mandant System Configuration Browse Tab
 *
 * @author mariia.myhulia
 * @since 07.11.2022
 */

Ext.define('PSAFS.view.admin.systemConfiguration.marketMandant.browse.MarketMandantSystemConfigurationBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsMarketMandantSystemConfigurationBrowseTab',

	requires: [
		'PSAFS.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid',
		'PSAFS.view.admin.systemConfiguration.marketMandant.browse.MarketMandantSystemConfigurationBrowseTabModel',
		'PSAFS.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail',
		'PSAFS.i18n',
		'PSAFS.view.admin.systemConfiguration.marketMandant.browse.MarketMandantSystemConfigurationBrowseTabModel'
	],


	viewModel: { type: 'psafsMarketMandantSystemConfigurationBrowseTabModel' },

	title: PSAFS.i18n.text.view.admin.systemConfiguration.browse.MarketMandantSystemConfigurationBrowseTab.TITLE,


	listeners: {
		refresh: function () {
			this.down('psafsMarketMandantSystemConfigurationGrid').lookupController().onRefresh();
		}
	},

	items: [
		{
			xtype: 'psafsMarketMandantSystemConfigurationGrid',
		}
	]
});