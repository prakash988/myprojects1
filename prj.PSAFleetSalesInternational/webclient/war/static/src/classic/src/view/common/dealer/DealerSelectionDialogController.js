/**
 * DealerSelectionDialogController
 *
 * @author Sreeraj Rajappan
 * @since 26-02-2018
 */
Ext.define('PSAFS.view.common.dealer.DealerSelectionDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsDealerSelectionDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RequestUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerItemOTOModel'
	],

	onShow: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('dialogMode'),
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL;

		dlg.setTitle(PSAFS.i18n.text.dealer.field.label.DEALER + '-' + modeLabel);
	},

	onDealerSelect: function (c, newVal) {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = {},
			mandantContext = vm.get('mandantContext');

		params.dealerId = Ext.isObject(newVal) ? newVal.id : newVal;
		params.mandantContext = mandantContext;

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/readDealerItem.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
					var data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('dealerItemData', data);
							vm.notify();
						});
					}
				}
			).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onOk: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			gridStore = vm.getParent().getStore('dealerGridStore'),
			record = gridStore.getModel().create(),
			dealerItemOTO = PSAFS.modelGen.dealer.DealerItemOTOModel.metadata,
			/**
			 * @type {PSAFS.dealer.DealerItemOTO}
			 */
			dealerData = vm.get('dealerItemData');

		record.beginEdit();

		record.set(dealerItemOTO.city.name, dealerData.city);
		record.set(dealerItemOTO.dealerId.name, dealerData.dealerId);
		record.set(dealerItemOTO.zip.name, dealerData.zip);
		record.set(dealerItemOTO.isActive.name, dealerData.isActive);
		record.set(dealerItemOTO.dealerNumber.name, dealerData.dealerNumber);
		record.set(dealerItemOTO.dealerName.name, dealerData.dealerName);
		record.set(dealerItemOTO.kamSalesAreaName.name, dealerData.kamSalesAreaName);
		record.set(dealerItemOTO.responsibleSalesAreaB2bUserName.name, dealerData.responsibleSalesAreaB2bUserName);
		record.set(dealerItemOTO.responsibleSalesAreaKamUserName.name, dealerData.responsibleSalesAreaKamUserName);
		record.set(dealerItemOTO.salesAreaName.name, dealerData.salesAreaName);
		record.set(dealerItemOTO.usedCarDealerTypeName.name, dealerData.usedCarDealerTypeName);

		vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.enabledForAll);

		gridStore.insert(0, record);
		record.endEdit();
		dlg.hide();
	},

	onCloseDialog: function () {
		this.getView().hide();
	}
});