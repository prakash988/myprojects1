/**
 * Payment Term Lead Time Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 14.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsPaymentTermLeadTimeBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeBrowseViewOTOModel',
		'PSAFS.view.admin.paymentTermLeadTime.dialog.PaymentTermLeadTimeDetailDialog',
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.admin.paymentterm.PaymentTermLeadTimeBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeBrowseViewOTOModel.metadata.paymentTermLeadTimeCreationPermissionLevel.name,
			d.paymentTermLeadTimeCreationPermissionLevel);
	},

	onOpenDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		let dlg = v.add({
			xtype: "psafsPaymentTermLeadTimeDetailDialog",
			viewModel: {
				data: {
					paymentTermLeadTimeId: vm.get('selectedRecord.paymentTermLeadTimeId')
				}
			}
		});
		dlg.on('datachanged',me.onRefresh, me);
		dlg.show();
	},

	onOpenNew: function () {
		const me = this,
			v = me.getView();

		let dlg = v.add({
			xtype: "psafsPaymentTermLeadTimeDetailDialog",
			viewModel: {
				data: {
					dialogMode: BC.utils.BehaviorUtils.modes.create
				}
			}
		});
		dlg.on('datachanged',me.onRefresh, me);
		dlg.show();
	},

	leadTimeInDaysRenderer: function (value){
		if(Ext.isEmpty(value)){
			return '';
		}
		return value + ' ' + PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.leadTimeInDays.DAYS
	}
});