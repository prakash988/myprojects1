/**
 * Market Mandant System Configuration Grid Controller
 *
 * @author mariia.myhulia
 * @since 08.11.2022
 */
Ext.define('PSAFS.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGridController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsMarketMandantSystemConfigurationGridController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail'
		// 'PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationBrowseViewOTOModel'
	],

	onRefresh: function () {
		const store = this.getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			d = data.data;

//PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationBrowseViewOTOModel
		// vm.set(PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationBrowseViewOTOModel.metadata.	marketMandantSystemConfigurationListExportPermissionLevel.name, d.marketMandantSystemConfigurationListExportPermissionLevel);
	},


	onItemdblclick: function (component, record) {
		this.showDetail(record.getId());
	},

	onDetailClick: function (component) {
		const selectedRecord = this.getViewModel().get('selectedRecord');
		if (selectedRecord) {
			this.showDetail(selectedRecord.getId());
		}
	},

	showDetail:function(id, mode = BC.utils.BehaviorUtils.modes.view){
let me = this;

		this.getView().add({
			xtype: 'psafsMarketMandantSystemConfigurationDetail',
			viewModel: {
				data: {
					systemConfigurationId: id,  //'D:dfa_financial_approval_authorization_rule.financial_approval_authorization_rule_id:1'
					dialogMode: mode,
				}
			},
			listeners:{
				datachanged: function (el) {
					me.onRefresh();
				}
			}
		}).show();
	},

});