/**
 * Financial Approval Type Detail Controller
 *
 * @author bretislav.kindl
 * @since 07.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetailController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalTypeDetailController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.finance.approval.type.ChangedFinancialApprovalTypeITOModel',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationItemOTOModel',
		'PSAFS.modelGen.finance.approval.type.NewFinancialApprovalTypeITOModel',
		'PSAFS.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialog',
		'PSAFS.view.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialog'
	],

	onRender: function () {
		const me = this,
			vm = me.getViewModel();

		// Make sure all the required formulae are evaluated first
		// vm.notify();
		me.onRefresh();
	},

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			mode = vm.get('tabMode'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'financialApprovalType/readFinancialApprovalTypeDetailForNew.json' : 'financialApprovalType/readFinancialApprovalTypeDetail.json';

		let params;

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params = {
				sourceFinancialApprovalTypeId: vm.get('sourceFinancialApprovalTypeId')
			}
		} else {
			params = {
				financialApprovalTypeId: vm.get('financialApprovalTypeId')
			}
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.finance.approval.type.FinancialApprovalTypeDetailOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('financialApprovalTypeData', data);
							vm.set('transactionId', data.transactionId);
							vm.set('financialApprovalTypeId', data.financialApprovalTypeId);
							vm.getStore('customerCategoryStore').loadRawData(data.financialApprovalCustomerCategoryList);
							if (BC.utils.BehaviorUtils.isEnabled(data.viewFinancialApprovalTypeNationalAuthorizationListPermissionLevel)) {
								vm.set('gridNationalConfig', {
									gridConfigCode: PSAFS.EnumMetadata.grid.FinancialApprovalTypeAuthorizationGridViewType.constants.DEFAULT.name
								});
							} else {
								vm.set('gridNationalConfig', null);
							}
							if (BC.utils.BehaviorUtils.isEnabled(data.viewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel)) {
								vm.set('gridInternationalConfig', {
									gridConfigCode: PSAFS.EnumMetadata.grid.FinancialApprovalTypeAuthorizationGridViewType.constants.DEFAULT.name
								});
							} else {
								vm.set('gridInternationalConfig', null);
							}
							vm.notify();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				v.setLoading();

				const params = {
					financialApprovalTypeId: vm.get('financialApprovalTypeId'),
					changeTimestamp: vm.get('financialApprovalTypeData.changeTimestamp')
				};

				BC.utils.RequestUtils
					.ajax({
						url: 'financialApprovalType/deleteFinancialApprovalType.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
					})
					.then(function (result) {
							if (result.success) {
								if (v.hasListener('datachanged')) {
									v.fireEvent('datachanged');
								}
								v.destroy();
							}
						}
					).always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseDataNational: function (store, data) {

		var vm = this.getViewModel(),
			/** @type {PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTO} */
			d = data.data;

		vm.set('national' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel.metadata.financialApprovalTypeAuthorizationListExportPermissionLevel.name, d.financialApprovalTypeAuthorizationListExportPermissionLevel);
		vm.set('national' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel.metadata.financialApprovalTypeAuthorizationCreationPermissionLevel.name, d.financialApprovalTypeAuthorizationCreationPermissionLevel);
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseDataInternational: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTO} */
			d = data.data;

		vm.set('international' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel.metadata.financialApprovalTypeAuthorizationListExportPermissionLevel.name, d.financialApprovalTypeAuthorizationListExportPermissionLevel);
		vm.set('international' + PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationBrowseViewOTOModel.metadata.financialApprovalTypeAuthorizationCreationPermissionLevel.name, d.financialApprovalTypeAuthorizationCreationPermissionLevel);
	},

	onEdit: function () {
		this.startTransaction();
	},

	startTransaction: function (mode = BC.utils.BehaviorUtils.modes.edit) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		let params = {
			financialApprovalTypeId: vm.get('financialApprovalTypeId')
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'financialApprovalType/startFinancialApprovalAuthorizationTransaction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.protocol.discount.ProtocolCarModelStartTransactionResultOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('transactionId', data.transactionId);
							if (mode === BC.utils.BehaviorUtils.modes.edit) {
								vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
							} else {
								vm.set('tabMode', BC.utils.BehaviorUtils.modes.create);
							}
							if (data.reloadRequired) {
								me.onRefresh();
							}
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onCancel: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		let params = {
			financialApprovalTypeId: vm.get('financialApprovalTypeId'),
			transactionId: vm.get('transactionId')
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'financialApprovalType/rollbackFinancialApprovalAuthorizationTransaction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					if (result.success) {
						vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			mode = vm.get('tabMode'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'financialApprovalType/createFinancialApprovalType.json' : 'financialApprovalType/modifyFinancialApprovalType.json';

		let params,
			financialApprovalCustomerCategoryIdList = [];

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('financialApprovalTypeData'), PSAFS.modelGen.finance.approval.type.NewFinancialApprovalTypeITOModel.metadata);
			params.sourceFinancialApprovalTypeId = vm.get('sourceFinancialApprovalTypeId');
			params.transactionId = vm.get('transactionId');
		} else {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('financialApprovalTypeData'), PSAFS.modelGen.finance.approval.type.ChangedFinancialApprovalTypeITOModel.metadata);
			params.transactionId = vm.get('transactionId');
		}

		let customerCategoryStoreData = vm.getStore('customerCategoryStore').getData().items;
		if (!Ext.isEmpty(customerCategoryStoreData)) {
			customerCategoryStoreData.forEach((item) => {
				financialApprovalCustomerCategoryIdList.push(item.getId());
			});
		}

		params.financialApprovalCustomerCategoryIdList = financialApprovalCustomerCategoryIdList;

		if (Ext.isEmpty(params.financialApprovalCustomerCategoryIdList)) {
			// PDA: This is temporary solution - we plan to use the bcMultiSelectorField when the lib.Sencha.bc.common 7.2.5 will have been used
			BC.utils.MessageUtils.showWarning('At least one customer category must be selected.');
			return;
		}

		if (Ext.isEmpty(vm.getStore('nationalGridStore').getData().items) && Ext.isEmpty(vm.getStore('internationalGridStore').getData().items)) {
			BC.utils.MessageUtils.showWarning('At least one authorization must be defined!');
			return;
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					if (result.success) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							if (mode === BC.utils.BehaviorUtils.modes.create) {
								var data = result.data;
								vm.set('financialApprovalTypeId', data.id);
							}
							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}
							vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
							me.onRefresh();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onCopy: function () {
		var me = this,
			vm = me.getViewModel();

		PSAFS.MainTabPanel.openFinancialApprovalTypeDetailTab(vm.get('financialApprovalTypeId'), BC.utils.BehaviorUtils.modes.create);
	},

	onBtnCreateNationalGrid: function () {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsFinancialApprovalTypeAuthorizationGroupDialog',
			viewModel: {
				data: {
					authorizationLevel: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationLevel.constants.NATIONAL.name,
					dialogMode: BC.utils.BehaviorUtils.modes.create
				}
			}
		});
		dlg.on('recordchanged', me.nationalGridReload, me);
		dlg.show();
	},

	onBtnDetailNationalGrid: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			record = vm.get('selectedNationalRecord'),
			dialogMode = this.resolveAuthorizationGroupDialogMode(record, vm.get('tabMode')),
			dlg = v.add({
				xtype: 'psafsFinancialApprovalTypeAuthorizationGroupDialog',
				viewModel: {
					data: {
						financialApprovalTypeAuthorizationId: record.get('financialApprovalTypeAuthorizationId'),
						authorizationLevel: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationLevel.constants.NATIONAL.name,
						dialogMode: dialogMode
					}
				}
			});
		dlg.on('recordchanged', me.nationalGridReload, me);
		dlg.show();
	},

	onBtnCreateInternationalGrid: function () {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsFinancialApprovalTypeAuthorizationGroupDialog',
			viewModel: {
				data: {
					authorizationLevel: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationLevel.constants.INTERNATIONAL.name,
					dialogMode: BC.utils.BehaviorUtils.modes.create
				}
			}
		});
		dlg.on('recordchanged', me.internationalGridReload, me);
		dlg.show();

	},

	onBtnDetailInternationalGrid: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			record = vm.get('selectedInternationalRecord'),
			dialogMode = this.resolveAuthorizationGroupDialogMode(record, vm.get('tabMode')),
			dlg = v.add({
				xtype: 'psafsFinancialApprovalTypeAuthorizationGroupDialog',
				viewModel: {
					data: {
						financialApprovalTypeAuthorizationId: record.get('financialApprovalTypeAuthorizationId'),
						authorizationLevel: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationLevel.constants.INTERNATIONAL.name,
						dialogMode: dialogMode
					}
				}
			});
		dlg.on('recordchanged', me.internationalGridReload, me);
		dlg.show();
	},

	resolveAuthorizationGroupDialogMode: function (record, tabMode) {
		if (tabMode === BC.utils.BehaviorUtils.modes.view) {
			return BC.utils.BehaviorUtils.modes.view;
		}
		if (record.get(PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationItemOTOModel.metadata.financialApprovalTypeAuthorizationModificationPermissionLevel.name)
			!== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			return BC.utils.BehaviorUtils.modes.view;
		}
		return BC.utils.BehaviorUtils.modes.edit;
	},

	nationalGridReload: function () {
		const me = this,
			vm = me.getViewModel(),
			store = vm.getStore('nationalGridStore');
		store.reload();
	},

	internationalGridReload: function () {
		const me = this,
			vm = me.getViewModel(),
			store = vm.getStore('internationalGridStore');
		store.reload();
	},

	onBtnDeleteNationalGrid: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			record = vm.get('selectedNationalRecord');

		let params = {
			financialApprovalTypeId: vm.get('financialApprovalTypeId'),
			financialApprovalTypeAuthorizationId: record.get('financialApprovalTypeAuthorizationId'),
			transactionId: vm.get('transactionId')
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'financialApprovalType/deleteFinancialApprovalTypeAuthorization.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					if (result.success) {
						vm.set('selectedNationalRecord', null);
						me.nationalGridReload();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onBtnDeleteInternationalGrid: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			record = vm.get('selectedInternationalRecord');

		let params = {
			financialApprovalTypeId: vm.get('financialApprovalTypeId'),
			financialApprovalTypeAuthorizationId: record.get('financialApprovalTypeAuthorizationId'),
			transactionId: vm.get('transactionId')
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'financialApprovalType/deleteFinancialApprovalTypeAuthorization.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					if (result.success) {
						vm.set('selectedInternationalRecord', null);
						me.internationalGridReload();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	// /**
	//  *
	//  * @param {PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationModificationResultOTO} newRecord
	//  */
	// nationalGridAddNewRecord: function (newRecord){
	// 	const me = this,
	// 		vm = me.getViewModel(),
	// 		store = vm.getStore('nationalGridStore');
	// 	store.loadRawData([newRecord.currentFinancialApprovalTypeAuthorizationItem], true);
	// },
	//
	// /**
	//  *
	//  * @param {PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationModificationResultOTO} newRecord
	//  */
	// nationalGridChangeRecord: function (newRecord){
	// 	const me = this;
	// 	me.nationalGridDeleteRecord();
	// 	me.nationalGridAddNewRecord(newRecord);
	// },
	//
	// nationalGridDeleteRecord: function (){
	// 	const me = this,
	// 		vm = me.getViewModel(),
	// 		store = vm.getStore('nationalGridStore');
	// 	store.remove(vm.get('selectedNationalRecord'));
	// 	vm.set('selectedNationalRecord', null);
	// },
	//
	// /**
	//  *
	//  * @param {PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationModificationResultOTO} newRecord
	//  */
	// internationalGridAddNewRecord: function (newRecord){
	// 	const me = this,
	// 		vm = me.getViewModel(),
	// 		store = vm.getStore('internationalGridStore');
	// 	store.loadRawData([newRecord.currentFinancialApprovalTypeAuthorizationItem], true);
	// },
	//
	// /**
	//  *
	//  * @param {PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationModificationResultOTO} newRecord
	//  */
	// internationalGridChangeRecord: function (newRecord){
	// 	const me = this;
	// 	me.internationalGridDeleteRecord();
	// 	me.internationalGridAddNewRecord(newRecord);
	// },
	//
	// internationalGridDeleteRecord: function (){
	// 	const me = this,
	// 		vm = me.getViewModel(),
	// 		store = vm.getStore('internationalGridStore');
	// 	store.remove(vm.get('selectedInternationalRecord'));
	// 	vm.set('selectedInternationalRecord', null);
	// },

	onUsersActionBtnClick: function (cmp, event){
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (!event.record) {
			return;
		}

		this.getViewModel().set('selectedRecord', event.record);
		let dlg = v.add({
			xtype: 'psafsFinancialApprovalTypeAuthorizationUserListDialog',
			viewModel: {
				data: {
					financialApprovalTypeAuthorizationId: vm.get('selectedRecord.financialApprovalTypeAuthorizationId'),
				}
			}
		});
		dlg.show();
	}
});