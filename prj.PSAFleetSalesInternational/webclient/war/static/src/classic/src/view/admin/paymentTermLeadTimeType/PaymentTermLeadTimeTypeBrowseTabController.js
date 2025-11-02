/**
 * Payment Term Lead Time Type Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 04.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsPaymentTermLeadTimeTypeBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeBrowseViewOTOModel',
		'PSAFS.view.admin.paymentTermLeadTimeType.dialog.PaymentTermLeadTimeTypeDetailDialog',
		'PSAFS.view.resource.localizationDialog.LocalizationDialog'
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
			/** @type {PSAFS.admin.paymentterm.PaymentTermLeadTimeTypeBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeBrowseViewOTOModel.metadata.paymentTermLeadTimeTypeCreationPermissionLevel.name,
			d.paymentTermLeadTimeTypeCreationPermissionLevel);
	},

	onOpenDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		let dlg = v.add({
			xtype: "psafsPaymentTermLeadTimeTypeDetailDialog",
			viewModel: {
				data: {
					paymentTermLeadTimeTypeId: vm.get('selectedRecord.paymentTermLeadTimeTypeId')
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
			xtype: "psafsPaymentTermLeadTimeTypeDetailDialog",
			viewModel: {
				data: {
					dialogMode: BC.utils.BehaviorUtils.modes.create
				}
			}
		});
		dlg.on('datachanged',me.onRefresh, me);
		dlg.show();
	},

	onLocalizationBtnClick: function (cmp, event){
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (!event.record) {
			return;
		}

		this.getViewModel().set('selectedRecord', event.record);
		let dlg = v.add({
			xtype: 'psafsLocalizationDialog',
			viewModel: {
				data: {
					resourceKeyId: vm.get('selectedRecord.resourceKeyId'),
				}
			}
		});
		dlg.on('datachanged',me.onRefresh, me);
		dlg.show();
	}
});