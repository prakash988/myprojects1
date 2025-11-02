/**
 * CustomerInterestBrowseSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.customer.interest.CustomerInterestBrowseSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerInterestBrowseSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CustomerInterestBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CustomerInterestDetailOTOModel'
	],

	onRender: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var store = this.getViewModel().getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.admin.CustomerInterestBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.admin.CustomerInterestBrowseViewOTOModel.metadata.customerInterestCreationPermissionLevel.name,
			d.customerInterestCreationPermissionLevel
		);
	},

	onOpenNew: function () {
		this.loadDetail(null, BC.utils.BehaviorUtils.modes.create)
	},

	onOpenDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			selection = vm.get('selectedRecord').data;

		if (selection) {
			me.loadDetail(selection.customerInterestId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	loadDetail: function (customerInterestId, mode) {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dlg = v.getInterestDialog(),
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL;

		vm.set('dialogMode', mode);
		vm.set('customerInterestId', customerInterestId);

		dlg.setTitle(PSAFS.i18n.text.customer.interest.dlg.title.ADDINTEREST + " - " + modeLabel);
		dlg.show();
		dlg.setLoading(true);

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('dialogData', {active: true});
			vm.notify();
			dlg.setLoading(false);
		}
		else {
			BC.utils.RequestUtils
				.ajax({
					url: 'admin/readCustomerInterestDetail.json',
					tContext: vm.get('tContext'),
					params: {
						customerInterestId: customerInterestId,
						mandantContext: vm.get('mandantContext')
					},
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {
					/**
					 * @type {PSAFS.admin.CustomerInterestDetailOTO} data
					 */
					var data = result.data;
					if (result.success && data) {

						vm.set('dialogData', data);

						var customerInterestTypeModificationPermission = PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestTypeModificationPermissionLevel.name,
							customerInterestDeletionPermission = PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestDeletionPermissionLevel.name,
							InterestModificationPermission = PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestModificationPermissionLevel.name;

						vm.set(customerInterestTypeModificationPermission, data.customerInterestTypeModificationPermissionLevel);
						vm.set(customerInterestDeletionPermission, data.customerInterestDeletionPermissionLevel);
						vm.set(InterestModificationPermission, data.customerInterestModificationPermissionLevel);

						vm.notify();
					}

				}).always(dlg.setLoading.bind(dlg, false))
				.done();
		}
	},

	onEdit: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dlg = v.getInterestDialog();

		dlg.setTitle(PSAFS.i18n.text.customer.interest.dlg.title.ADDINTEREST + " - " + BC.i18n.text.common.btn.edit.LABEL);
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onDelete: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getInterestDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'admin/deleteCustomerInterest.json',
						params: {
							customerInterestId: vm.get('customerInterestId'),
							mandantContext: vm.get('mandantContext')
						},
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {
							me.onCloseDialog();
							me.onRefresh();
						}
					}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		});
	},

	onSave: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getInterestDialog(),
			form = dlg.getForm(),
			dlgMode = vm.get('dialogMode'),
			url = dlgMode === BC.utils.BehaviorUtils.modes.create ?
				'admin/createCustomerInterest.json' : 'admin/modifyCustomerInterest.json',
			params;

		if (!form.isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid({mandantContext: vm.get('mandantContext')});
			return; // submit canceled
		}
		dlg.setLoading();

		params = me.createCustomerInterestParams();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					var data = result.data;

					if (dlgMode === BC.utils.BehaviorUtils.modes.create) {
						vm.set('customerInterestId', data.id);
						me.loadDetail(data.id, BC.utils.BehaviorUtils.modes.view);
					}
					else {
						me.loadDetail(vm.get('customerInterestId'), BC.utils.BehaviorUtils.modes.view);
					}

					vm.notify();
					me.onRefresh();
				}
				else {
					BC.utils.MessageUtils.showRequestResult(result, {mandantContext: vm.get('mandantContext')});
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	createCustomerInterestParams: function () {
		var me = this,
			vm = me.getViewModel(),
			dlgMode = vm.get('dialogMode'),
			/**
			 * @type {PSAFS.admin.CustomerInterestDetailOTO} dlgData
			 */
			dlgData = vm.get('dialogData'),
			/**
			 * @type {PSAFS.admin.NewCustomerInterestITO / PSAFS.admin.ChangedCustomerInterestITO} params
			 */
			params = {};

		var customerInterestName = dlgData.customerInterestName,
			customerInterestNameList = customerInterestName.split(',');

		params.active = dlgData.active || false;
		params.customerInterestGroupId = Ext.isObject(dlgData.customerInterestGroup) ? dlgData.customerInterestGroup.id : dlgData.customerInterestGroup;

		if (dlgMode === BC.utils.BehaviorUtils.modes.create) {
			params.customerInterestNameList = customerInterestNameList;
		}
		else {
			params.changeTimestamp = dlgData.changeTimestamp;
			params.customerInterestId = dlgData.customerInterestId;
			params.customerInterestName = dlgData.customerInterestName;
		}

		return params;
	},

	onCancel: function () {
		var me = this,
			vm = me.getViewModel(),
			selection = vm.get('selectedRecord');

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.loadDetail(selection.id, BC.utils.BehaviorUtils.modes.view);
				}
			}, {
				mandantContext: vm.get('mandantContext')
			}
		);
	},

	onCloseDialog: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getInterestDialog();

		dlg.hide();
	},

	onInterestTypeChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			customerInterestGroupCombo = v.lookupReference('customerInterestGroupCombo');

		vm.set('customerInterestType', newVal);
		customerInterestGroupCombo.setValue(null);
		vm.notify();

		if(newVal){
			vm.getStore('customerInterestGroupStore').reload();
		}
	}
});