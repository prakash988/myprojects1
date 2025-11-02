/**
 * External System Configuration Grid Controller
 *
 * @author mariia.myhulia
 * @since 08.11.2022
 */
Ext.define('PSAFS.component.grid.systemConfiguration.external.ExternalSystemConfigurationGridController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsExternalSystemConfigurationGridController',

	requires: [
		'PSAFS.view.admin.systemConfiguration.external.dialog.ExternalSystemConfigurationDetail'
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
        // prepared for its detail dialog
	},


	onDetailClick: function (store, data) {
		const selectedRecord = this.getViewModel().get('selectedRecord');
		if (selectedRecord) {
			this.showDetail(selectedRecord.getId());
		}
	},

	onItemdblclick: function (component, record) {
		this.showDetail(record.getId());
	},

	showDetail:function(id){
		let me = this;

		this.getView().add({
			xtype: 'psafsExternalSystemConfigurationDetail',
			viewModel: {
				data: {
					externalSystemConfigurationId: id,  //'D:dfa_financial_approval_authorization_rule.financial_approval_authorization_rule_id:1'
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