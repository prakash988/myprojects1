/**
 * Customer Branch List Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 06.05.2021
 */
Ext.define('PSAFS.view.admin.customerBranch.CustomerBranchListBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerBranchListBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.customerbranch.ChangedCustomerBranchITOModel',
		'PSAFS.modelGen.admin.customerbranch.CustomerBranchBrowseViewOTOModel',
		'PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel',
		'PSAFS.modelGen.admin.customerbranch.NewCustomerBranchITOModel'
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
			/** @type {PSAFS.admin.customerbranch.CustomerBranchBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.admin.customerbranch.CustomerBranchBrowseViewOTOModel.metadata.customerBranchCreationPermissionLevel.name,
			d.customerBranchCreationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.customerbranch.CustomerBranchBrowseViewOTOModel.metadata.customerBranchListExportPermissionLevel.name,
			d.customerBranchListExportPermissionLevel);
	},

	loadDetail: function (customerBranchId, mode) {
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getCustomerBranchDialog(),
			form = dlg.getForm(),
			marketCombo = me.lookupReference('marketComboBox'),
			url = mode === BC.utils.BehaviorUtils.modes.create ?
				'customerBranch/readCustomerBranchDetailForNewDealerDocument.json' : 'customerBranch/readCustomerBranchDetail.json',
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL;
		let params = {};

		if (mode !== BC.utils.BehaviorUtils.modes.create) {
			params = {
				customerBranchId: customerBranchId
			}
		}

		vm.set('customerBranchId', customerBranchId);

		dlg.setTitle(vm.get('branchTitleName') + " - " + modeLabel);
		dlg.show();
		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.admin.customerbranch.CustomerBranchDetailOTO} data
				 */
				const data = result.data;
				if (result.success && data) {

					vm.set('dialogData', data);
					vm.set('dialogMode', mode);

					if (mode === BC.utils.BehaviorUtils.modes.create) {
						vm.set('customerBranchId', data.customerBranchId);
					}
					vm.set(PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.customerBranchDeletionPermissionLevel.name,
						data.customerBranchDeletionPermissionLevel);
					vm.set(PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.marketFieldPermissionLevel.name,
						data.marketFieldPermissionLevel);
					vm.set(PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.activeFieldPermissionLevel.name,
						data.activeFieldPermissionLevel);

					vm.notify();
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onMarketSelect: function (comboBox, selection) {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogData.market', selection.data);
	},

	onOpenNew: function () {
		const me = this,
			vm = me.getViewModel();

		vm.set('customerBranchId', null);
		vm.set('dialogData', null);
		me.loadDetail(null, BC.utils.BehaviorUtils.modes.create)
	},

	onOpenDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.admin.customerbranch.CustomerBranchDetailOTO}
			 */
			selection = vm.get('selectedRecord').data;

		if (selection) {
			vm.set('customerBranchId', selection.customerBranchId);
			me.loadDetail(selection.customerBranchId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			changeTimestamp = vm.get('dialogData.changeTimestamp'),
			customerBranchId = vm.get('dialogData.customerBranchId');
		let params = {};

		params.changeTimestamp = changeTimestamp;
		params.customerBranchId = customerBranchId;

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				v.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'customerBranch/deleteCustomerBranch.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {
							BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
								if (v.hasListener('datachanged')) {
									v.fireEvent('datachanged');
								}
								me.onCloseDialog();
							});
						}
					}).always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel(),
			titleName = vm.get('branchTitleName'),
			dlg = me.getView().getCustomerBranchDialog();

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);

		dlg.setTitle(titleName + " - " + BC.i18n.text.common.btn.edit.LABEL);
	},

	createBranchRequestParams: function () {
		const me = this,
			vm = me.getViewModel(),
			dlgMode = vm.get('dialogMode'),
			/**
			 * @type {PSAFS.admin.customerbranch.CustomerBranchDetailOTO} dialogData
			 */
			dialogData = vm.get('dialogData');
		let /**
		 * @type {PSAFS.admin.customerbranch.NewCustomerBranchITO|PSAFS.admin.customerbranch.ChangedCustomerBranchITO} params
		 */
		r;

		if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
			r = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.admin.customerbranch.ChangedCustomerBranchITOModel.metadata);
		} else {
			r = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.admin.customerbranch.NewCustomerBranchITOModel.metadata);
		}
		return r;
	},

	onSave: function () {
		const view = this.getView(),
			me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getCustomerBranchDialog(),
			dlgMode = vm.get('dialogMode'),
			params = me.createBranchRequestParams(),
			url = dlgMode === BC.utils.BehaviorUtils.modes.edit ?
				'customerBranch/updateCustomerBranch.json' : 'customerBranch/createCustomerBranch.json';

		if (!dlg.getForm().isValid()) {
			return;
		}

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
						me.loadDetail(vm.get('customerBranchId'), BC.utils.BehaviorUtils.modes.view);
					} else {
						me.loadDetail(result.data.id, BC.utils.BehaviorUtils.modes.view);
					}
					if (view.hasListener('datachanged')) {
						view.fireEvent('datachanged');
					}
				} else {
					BC.utils.MessageUtils.showRequestResult(result);
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCancel: function () {
		const me = this,
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode');

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			me.onCloseDialog();
		} else {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.loadDetail(vm.get('customerBranchId'), BC.utils.BehaviorUtils.modes.view);
					}
				}
			);
		}
	},

	onCloseDialog: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogData', null);
		vm.set('customerBranchId', null);
		this.getView().getCustomerBranchDialog().hide();
	}
});