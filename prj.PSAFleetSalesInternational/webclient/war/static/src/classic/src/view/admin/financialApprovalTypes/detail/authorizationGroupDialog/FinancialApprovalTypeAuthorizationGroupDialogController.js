/**
 * Financial Approval Type Authorization Group Dialog Controller
 *
 * @author bretislav.kindl
 * @since 12.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalTypeAuthorizationGroupDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.finance.approval.type.ChangedFinancialApprovalTypeAuthorizationITOModel',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemITOModel',
		'PSAFS.modelGen.finance.approval.type.NewFinancialApprovalTypeAuthorizationITOModel'
	],

	uses: [
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTOModel'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			mode = vm.get('dialogMode'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'financialApprovalType/readFinancialApprovalTypeAuthorizationDetailForNew.json' : 'financialApprovalType/readFinancialApprovalTypeAuthorizationDetail.json';

		let params = {
			financialApprovalTypeId: vm.get('financialApprovalTypeId'),
			transactionId: vm.get('transactionId')
		};

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params.authorizationLevel = vm.get('authorizationLevel');
		} else {
			params.financialApprovalTypeAuthorizationId = vm.get('financialApprovalTypeAuthorizationId');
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
					 * @type{PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTO} data
					 */
					const data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('dialogData', data);
							if (data.authorizationLevel.id === PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationLevel.constants.INTERNATIONAL.name) {
								vm.getStore('marketRestrictionStore').loadRawData(data.marketRestrictionList);
							} else {
								vm.getStore('restrictionListStore').loadRawData(data.restrictionList);
							}
							if (mode === BC.utils.BehaviorUtils.modes.create && !BC.utils.BehaviorUtils.isEnabled(data.financialApprovalTypeAuthorizationModificationPermissionLevel)) {
								vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
							}
							vm.notify();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			mode = vm.get('dialogMode'),
			/**
			 * @type{PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationDetailOTO} dialogData
			 */
			dialogData = vm.get('dialogData'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'financialApprovalType/createFinancialApprovalTypeAuthorization.json' : 'financialApprovalType/modifyFinancialApprovalTypeAuthorization.json';

		let params;

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.finance.approval.type.NewFinancialApprovalTypeAuthorizationITOModel.metadata);
			params.transactionId = vm.get('transactionId');
		} else {
			params = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.finance.approval.type.ChangedFinancialApprovalTypeAuthorizationITOModel.metadata);
			params.financialApprovalTypeAuthorizationId = vm.get('financialApprovalTypeAuthorizationId');
			params.transactionId = vm.get('transactionId');
		}
		params.financialApprovalTypeId = vm.get('financialApprovalTypeId');

		if (BC.utils.BehaviorUtils.isEnabled(dialogData.marketRestrictionFieldPermissionLevel)) {
			let marketRestrictionIdList = [],
				marketRestrictionData = vm.getStore('marketRestrictionStore').getData().items;
			marketRestrictionData.forEach((item) => {
				marketRestrictionIdList.push(item.getId());
			});
			params.marketRestrictionIdList = marketRestrictionIdList;

			if (Ext.isEmpty(params.marketRestrictionIdList) && params.marketRestrictionType !== PSAFS.EnumMetadata.finance.approval.type.FinancialApprovalTypeAuthorizationMarketRestrictionType.constants.IGNORE.name) {
				BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialogController.msg.MARKET_IS_MANDATORY);
				return;
			}
		}

		if (BC.utils.BehaviorUtils.isEnabled(dialogData.restrictionFieldPermissionLevel)) {
			let restrictionList = [],
				restrictionListData = vm.getStore('restrictionListStore').getData().items;
			restrictionListData.forEach((item) => {
				if (item.get('volumeThreshold') !== null || item.get('marginThreshold') !== null) {
					restrictionList.push(BC.utils.RecordUtils.getByTOMetadata(item.getData(), PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemITOModel.metadata));
				}
			});
			params.restrictionList = restrictionList;
		} else {
			params.restrictionList = null;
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
					 * @type{PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationModificationResultOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							if (mode === BC.utils.BehaviorUtils.modes.create) {
								// vm.set('dialogData', data.currentFinancialApprovalTypeAuthorizationItem);
								// vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
								// vm.set('financialApprovalTypeAuthorizationId', data.currentFinancialApprovalTypeAuthorizationItem.financialApprovalTypeAuthorizationId);
							}
							if (v.hasListener('recordchanged')) {
								v.fireEvent('recordchanged', data);
							}
							me.onCloseDialog();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onCancel: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		me.onRefresh();
	},

	onCloseDialog: function () {
		this.getView().destroy();
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			financialApprovalTypeId: vm.get('financialApprovalTypeId'),
			financialApprovalTypeAuthorizationId: vm.get('financialApprovalTypeAuthorizationId'),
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
						if (v.hasListener('recordchanged')) {
							v.fireEvent('recordchanged');
						}
						v.destroy();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onBtnCreateAddRestriction: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('restrictionDialogData', null);
		vm.set('selectedRestrictionRecord', null);
		me.openRestrictionDialog();
	},

	onBtnEditAddRestriction: function () {
		const me = this,
			vm = me.getViewModel(),
			m = PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTOModel.metadata,
			record = vm.get('selectedRestrictionRecord');

		let restrictionDialogData = {
			volumeThreshold: record.get(m.volumeThreshold.name),
			marginThreshold: record.get(m.marginThreshold.name),
			market: {
				'id': record.get(m.marketId.name),
				'text': record.get(m.marketName.name)
			}
		};

		if (record.get('marketId') === null) {
			vm.set('specialAllRecordFlag', true);
		}
		vm.set('restrictionDialogData', restrictionDialogData);
		me.openRestrictionDialog();
	},

	onBtnDeleteRestriction: function () {
		const me = this,
			vm = me.getViewModel(),
			record = vm.get('selectedRestrictionRecord');
		vm.getStore('restrictionListStore').remove(record);
		vm.set('selectedRestrictionRecord', null);
	},

	openRestrictionDialog: function () {
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getRestrictionDialog();
		let excludedMarketIdList = [],
			restrictionListData = vm.getStore('restrictionListStore').getData().items;
		restrictionListData.forEach((item) => {
			if (item.get('marketId')) {
				excludedMarketIdList.push(item.get('marketId'));
			}
		});
		vm.set('excludedMarketIdList', excludedMarketIdList);
		vm.notify();
		vm.getStore('availableVolumeMarketRestrictionStore').reload();
		dlg.show();
	},

	onCloseRestrictionDialog: function () {
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getRestrictionDialog();
		vm.set('restrictionDialogData', null);
		vm.set('specialAllRecordFlag', false);
		dlg.hide();
	},

	onSaveRestrictionDialog: function () {
		const me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTO} record
			 */
			record = vm.get('selectedRestrictionRecord'),
			restrictionListStore = vm.getStore('restrictionListStore'),
			dlgRecord = vm.get('restrictionDialogData'),
			dlg = me.getView().getRestrictionDialog();
		let newRecord = {
			marketId: BC.utils.RecordUtils.idOf(dlgRecord.market),
			marketName: dlg.down('[name=market]').rawValue,
			volumeThreshold: dlgRecord.volumeThreshold,
			marginThreshold: dlgRecord.marginThreshold
		};
		if (vm.get('specialAllRecordFlag')) {
			newRecord.marketId = null;
			newRecord.marketName = record.get('marketName');
		}
		if (!Ext.isEmpty(record)) {
			restrictionListStore.remove(record);
		}
		restrictionListStore.add(newRecord);
		me.onCloseRestrictionDialog();
	},

	onMarketRestrictionTypeSelect: function (cmp, record) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		if (cmp.hasFocus && record.getId() === PSAFS.EnumMetadata.finance.approval.type.FinancialApprovalTypeAuthorizationMarketRestrictionType.constants.IGNORE.name) {
			vm.getStore('marketRestrictionStore').removeAll();
		}
	}

});