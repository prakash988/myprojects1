/**
 * PromoteAction BaseData SubTab Controller
 *
 * @author vivek.gn
 * @since 8/2/2019
 */
Ext.define('SDBP.view.planning.monetary.baseData.PromoteActionBaseDataSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionBaseDataSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.ChangedPromoteActionITOModel',
		'SDBP.modelGen.planning.monetary.action.ChangedPromoteActionVersionITOModel',
		'SDBP.modelGen.planning.monetary.action.NewPromoteActionITOModel',
		'SDBP.modelGen.planning.monetary.action.NewPromoteActionVersionITOModel',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel'
	],


	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = { promoteActionVersionId: vm.get('promoteActionVersionId') },
			tabMode = vm.get('tabMode');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: tabMode === BC.utils.BehaviorUtils.modes.create ? 'promoteAction/readPromoteActionBaseDataForNew.json' : 'promoteAction/readPromoteActionBaseData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.monetary.action.PromoteActionDataOTO} */
				var data = result.data;
				if (result.success && data) {

					vm.set('promoteActionBaseDataRecord', data.promoteActionBaseData);
					//vm.notify();
					vm.set('promoteActionVersionBaseDataRecord', data.promoteActionVersionBaseData);
					vm.set('promoteActionFieldDescriptorList', data.promoteActionBaseData.fieldDescriptorList);
					vm.set('promoteActionVersionBaseDataRecordCopy', data.promoteActionVersionBaseData);
					vm.set('promoteActionCopyingPermissionLevel', data.promoteActionCopyingPermissionLevel);
					vm.set('promoteActionVersionCopyingPermissionLevel', data.promoteActionVersionCopyingPermissionLevel);
					vm.set('promoteActionVersionCreationPermissionLevel', data.promoteActionVersionCreationPermissionLevel);
					vm.set('promoteActionVersionModificationPermissionLevel', data.promoteActionVersionModificationPermissionLevel);
					vm.set('planningYearModificationPermissionLevel', data.promoteActionBaseData.planningYearModificationPermissionLevel);
					vm.set('promoteActionCarBrandModificationPermissionLevel', data.promoteActionBaseData.promoteActionCarBrandModificationPermissionLevel);
					vm.set('baselineBudgetModificationPermissionLevel', data.promoteActionBaseData.baselineBudgetModificationPermissionLevel);
					vm.set('dataSourceTypeModificationPermissionLevel', data.promoteActionBaseData.dataSourceTypeModificationPermissionLevel);
					vm.set('saleTypeModificationPermissionLevel', data.promoteActionBaseData.saleTypeModificationPermissionLevel);
					vm.set('promoteActionTypeModificationPermissionLevel', data.promoteActionBaseData.promoteActionTypeModificationPermissionLevel);
					vm.set('volumeBasisVersionModificationPermissionLevel', data.promoteActionVersionBaseData.volumeBasisVersionModificationPermissionLevel);
					vm.set('validTimePeriodModificationPermissionLevel', data.promoteActionVersionBaseData.validTimePeriodModificationPermissionLevel);

					vm.notify(); //PDA: vm.notify() has to be here otherwise all radioGroups are not well populated with data and are editable in "view mode

					vm.getParent().isCreateMode()
						? vm.set('slaveTabMode', vm.get('tabMode'))
						: v.refreshMode();
					v.lookupReference('promoteActionBaseDataFormPanel').validate();
					v.lookupReference('promoteActionVersionBaseDataFormPanel').validate();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onPlanningYearComboSelect: function (combo, newVal, oldVal) {
		const vm = this.getViewModel();

		if (combo.getSelection()) {
			if ((combo.hasFocus || (combo.getPicker() && combo.getPicker().hasFocus))
				&& combo.getSelection().getData().text !== new Date(vm.get('promoteActionVersionBaseDataRecord').validSince).getFullYear()) {
				if (!Ext.isEmpty(oldVal)) {
					vm.set('promoteActionVersionBaseDataRecord.volumeBasisVersion', null);
					vm.set('promoteActionVersionBaseDataRecord.validSince', null);
					vm.set('promoteActionVersionBaseDataRecord.validUntil', null);
					this.clearConditionMultiselectorsValue();
				}
				vm.set('promoteActionBaseDataRecord.promoteActionCarBrand', null);
				vm.set('promoteActionBaseDataRecord.baselineBudget', null);

				const volumeBasisStore = this.getStore('volumeBasisVersionStore'),
					promoteActionCarBrandStore = this.getStore('promoteActionCarBrandStore'),
					baselineBudgetStore = this.getStore('baselineBudgetStore');

				if (volumeBasisStore) {
					volumeBasisStore.reset();
					//volumeBasisStore.reload();
				}

				if (promoteActionCarBrandStore) {
					promoteActionCarBrandStore.reset();
					//volumeBasisStore.reload();
				}
				if (baselineBudgetStore) {
					baselineBudgetStore.reset();
				}
			}
		}
	},

	onCarBrandComboSelect: function (combo, newVal, oldVal) {
		if (combo.hasFocus || (combo.getPicker() && combo.getPicker().hasFocus)) {
			const vm = this.getViewModel(),
				baselineBudgetStore = vm.getStore('baselineBudgetStore');

			if (baselineBudgetStore) {
				baselineBudgetStore.reset();
			}

			if (!Ext.isEmpty(oldVal)) {
				vm.set('promoteActionVersionBaseDataRecord.carModelCondition', {
					conditionActive: vm.get('promoteActionVersionBaseDataRecord.carModelCondition.conditionActive'),
					conditionItemList: [],
					mandatory: vm.get('promoteActionVersionBaseDataRecord.carModelCondition.mandatory'),
					conditionModificationPermissionLevel: vm.get('promoteActionVersionBaseDataRecord.carModelCondition.conditionModificationPermissionLevel')
				});
				vm.set('promoteActionBaseDataRecord.baselineBudget', null);
			}
		}
	},

	onEdit: function () {
		this.getViewModel().set('slaveTabMode', BC.utils.BehaviorUtils.modes.edit);
		this.getViewModel().set('baseDataAction', SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_MODIFICATION.name);
	},

	onEditCancel: function () {
		const me = this;
		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				me.doEditCancel();
			}
		});
	},

	doEditCancel: function () {
		const vm = this.getViewModel();

		if (vm.isCreateMode()) {
			this.onClose();
		}
		vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
		vm.set('baseDataAction', SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_MODIFICATION.name);
		//v.fireEvent('reloadDetailData');
		this.onRefresh();
	},

	onSave: function () {
		var me = this,
			vm = me.getViewModel(),
			cOperationType = SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants,
			baseDataAction = vm.get('baseDataAction');

		if (baseDataAction === cOperationType.PROMOTE_ACTION_MODIFICATION.name) {
			me.modifyPromoteAction();
		} else if (baseDataAction === cOperationType.PROMOTE_ACTION_COPYING.name || baseDataAction === cOperationType.PROMOTE_ACTION_CREATION.name) {
			me.newPromoteAction();
		} else if (baseDataAction === cOperationType.PROMOTE_ACTION_VERSION_CREATION.name) {
			me.newPromoteActionVersion();
		} else if (baseDataAction === cOperationType.PROMOTE_ACTION_VERSION_COPYING.name) {
			me.copyPromoteActionVersion();
		} else {
			throw 'Unsupported operation ' + baseDataAction;
		}
	},

	copyPromoteActionVersion: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			paramsBaseData = BC.utils.RecordUtils.getByTOMetadata(
				vm.get('promoteActionBaseDataRecord'),
				SDBP.modelGen.planning.monetary.action.ChangedPromoteActionITOModel.metadata),
			validate = {},
			paramsVersion = BC.utils.RecordUtils.getByTOMetadata(
				vm.get('promoteActionVersionBaseDataRecord'),
				SDBP.modelGen.planning.monetary.action.NewPromoteActionVersionITOModel.metadata),
			params = {};

		validate.errorFlag = false;
		paramsVersion.carModelCondition = this.createPromoteActionConditionITO(paramsVersion.carModelCondition, validate);
		paramsVersion.customerCategoryCondition = this.createPromoteActionConditionITO(paramsVersion.customerCategoryCondition, validate);
		paramsVersion.externalActionCondition = this.createExternalPromoteActionConditionITO(paramsVersion.externalActionCondition, validate);
		paramsVersion.validSince = paramsVersion.validSince ?
			BC.utils.DateUtils.formatDate(paramsVersion.validSince, BC.utils.DateUtils.formats.SERVER) : null;
		paramsVersion.validUntil = paramsVersion.validUntil ?
			BC.utils.DateUtils.formatDate(paramsVersion.validUntil, BC.utils.DateUtils.formats.SERVER) : null;

		paramsBaseData.dataSourceType = (paramsBaseData.dataSourceType && vm.get('dataSourceTypeModeBehavior').edit.name !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
			? paramsBaseData.dataSourceType : null;

		paramsBaseData.salesType = (paramsBaseData.salesType && vm.get('salesTypeModeBehavior').create.name !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
			? paramsBaseData.salesType : null;

		params.promoteAction = paramsBaseData;
		params.promoteActionVersion = paramsVersion;
		params.sourcePromoteActionVersionId = vm.get('promoteActionVersionId');

		if (!this.lookupReference('promoteActionBaseDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}
		if (!this.lookupReference('promoteActionVersionBaseDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}

		if (validate.errorFlag === true) {
			return;
		}

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/copyPromoteActionVersion.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					if (v.hasListener('datachanged')) {
						vm.set('promoteActionVersionId', result.data.id);
						var dataChangedArgs = {
							idName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionId.name,
							idValue: vm.get('promoteActionId'),
							recordState: BC.utils.RecordUtils.recordState.UPDATED
						};
						v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
					}
					vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
					vm.set('baseDataAction', SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_MODIFICATION.name);
				} else {
					me.manageErrorFromServer(result);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	newPromoteActionVersion: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			paramsBaseData = BC.utils.RecordUtils.getByTOMetadata(
				vm.get('promoteActionBaseDataRecord'),
				SDBP.modelGen.planning.monetary.action.ChangedPromoteActionITOModel.metadata),
			validate = {},
			paramsVersion = BC.utils.RecordUtils.getByTOMetadata(
				vm.get('promoteActionVersionBaseDataRecord'),
				SDBP.modelGen.planning.monetary.action.NewPromoteActionVersionITOModel.metadata),
			params = {};

		validate.errorFlag = false;
		paramsVersion.carModelCondition = this.createPromoteActionConditionITO(paramsVersion.carModelCondition, validate);
		paramsVersion.customerCategoryCondition = this.createPromoteActionConditionITO(paramsVersion.customerCategoryCondition, validate);
		paramsVersion.externalActionCondition = this.createExternalPromoteActionConditionITO(paramsVersion.externalActionCondition, validate);
		paramsVersion.validSince = paramsVersion.validSince ?
			BC.utils.DateUtils.formatDate(paramsVersion.validSince, BC.utils.DateUtils.formats.SERVER) : null;
		paramsVersion.validUntil = paramsVersion.validUntil ?
			BC.utils.DateUtils.formatDate(paramsVersion.validUntil, BC.utils.DateUtils.formats.SERVER) : null;

		paramsBaseData.dataSourceType = (paramsBaseData.dataSourceType && vm.get('dataSourceTypeModeBehavior').edit.name !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
			? paramsBaseData.dataSourceType : null;

		paramsBaseData.salesType = (paramsBaseData.salesType && vm.get('salesTypeModeBehavior').edit.name !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
			? paramsBaseData.salesType : null;

		params.promoteAction = paramsBaseData;
		params.promoteActionVersion = paramsVersion;

		if (!this.lookupReference('promoteActionBaseDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}
		if (!this.lookupReference('promoteActionVersionBaseDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}

		if (validate.errorFlag === true) {
			return;
		}

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/createPromoteActionVersion.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('promoteActionVersionId', result.data.id);
					if (v.hasListener('datachanged')) {
						var dataChangedArgs = {
							idName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionId.name,
							idValue: vm.get('promoteActionId'),
							recordState: BC.utils.RecordUtils.recordState.UPDATED
						};
						v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
					}
					vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
					vm.set('baseDataAction', SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_MODIFICATION.name);
				} else {
					me.manageErrorFromServer(result);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	newPromoteAction: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			paramsBaseData = BC.utils.RecordUtils.getByTOMetadata(
				vm.get('promoteActionBaseDataRecord'),
				SDBP.modelGen.planning.monetary.action.NewPromoteActionITOModel.metadata),
			validate = {},
			paramsVersion = BC.utils.RecordUtils.getByTOMetadata(
				vm.get('promoteActionVersionBaseDataRecord'),
				SDBP.modelGen.planning.monetary.action.NewPromoteActionVersionITOModel.metadata),
			params = {};

		validate.errorFlag = false;
		paramsVersion.carModelCondition = this.createPromoteActionConditionITO(paramsVersion.carModelCondition, validate);
		paramsVersion.customerCategoryCondition = this.createPromoteActionConditionITO(paramsVersion.customerCategoryCondition, validate);
		paramsVersion.externalActionCondition = this.createExternalPromoteActionConditionITO(paramsVersion.externalActionCondition, validate);
		paramsVersion.validSince = paramsVersion.validSince ?
			BC.utils.DateUtils.formatDate(paramsVersion.validSince, BC.utils.DateUtils.formats.SERVER) : null;
		paramsVersion.validUntil = paramsVersion.validUntil ?
			BC.utils.DateUtils.formatDate(paramsVersion.validUntil, BC.utils.DateUtils.formats.SERVER) : null;

		paramsBaseData.dataSourceType = (paramsBaseData.dataSourceType && vm.get('dataSourceTypeModeBehavior').create.name !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
			? paramsBaseData.dataSourceType : null;

		paramsBaseData.salesType = (paramsBaseData.salesType && vm.get('salesTypeModeBehavior').create.name !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
			? paramsBaseData.salesType : null;

		if (!this.lookupReference('promoteActionBaseDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}
		if (!this.lookupReference('promoteActionVersionBaseDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}

		if (validate.errorFlag === true) {
			return;
		}

		params.promoteAction = paramsBaseData;
		params.promoteActionVersion = paramsVersion;
		params.resetOfPromoteActionPlanEnabled = false;

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/createPromoteAction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('promoteActionId', result.data.id);
					vm.set('promoteActionVersionId', null);

					if (v.hasListener('datachanged')) {
						var dataChangedArgs = {
							idName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionId.name,
							idValue: vm.get('promoteActionId'),
							recordState: BC.utils.RecordUtils.recordState.INSERTED
						};
						v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
					}
					vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
					vm.set('baseDataAction', SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_MODIFICATION.name);
				} else {
					me.manageErrorFromServer(result);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	modifyPromoteAction: function (resetOfPromoteActionPlanEnabled) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			paramsBaseData = BC.utils.RecordUtils.getByTOMetadata(
				vm.get('promoteActionBaseDataRecord'),
				SDBP.modelGen.planning.monetary.action.ChangedPromoteActionITOModel.metadata),
			validate = {},
			paramsVersion = BC.utils.RecordUtils.getByTOMetadata(
				vm.get('promoteActionVersionBaseDataRecord'),
				SDBP.modelGen.planning.monetary.action.ChangedPromoteActionVersionITOModel.metadata),
			params = {};

		validate.errorFlag = false;
		paramsVersion.carModelCondition = this.createPromoteActionConditionITO(paramsVersion.carModelCondition, validate);
		paramsVersion.customerCategoryCondition = this.createPromoteActionConditionITO(paramsVersion.customerCategoryCondition, validate);
		paramsVersion.externalActionCondition = this.createExternalPromoteActionConditionITO(paramsVersion.externalActionCondition, validate);
		paramsVersion.validSince = paramsVersion.validSince ?
			BC.utils.DateUtils.formatDate(paramsVersion.validSince, BC.utils.DateUtils.formats.SERVER) : null;
		paramsVersion.validUntil = paramsVersion.validUntil ?
			BC.utils.DateUtils.formatDate(paramsVersion.validUntil, BC.utils.DateUtils.formats.SERVER) : null;

		paramsBaseData.dataSourceType = (paramsBaseData.dataSourceType && vm.get('dataSourceTypeModeBehavior').edit.name !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
			? paramsBaseData.dataSourceType : null;

		paramsBaseData.salesType = (paramsBaseData.salesType && vm.get('salesTypeModeBehavior').edit.name !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
			? paramsBaseData.salesType : null;

		params.promoteAction = paramsBaseData;
		params.promoteActionVersion = paramsVersion;
		params.resetOfPromoteActionPlanEnabled = resetOfPromoteActionPlanEnabled ? resetOfPromoteActionPlanEnabled : false;


		if (!this.lookupReference('promoteActionBaseDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}
		if (!this.lookupReference('promoteActionVersionBaseDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}

		if (validate.errorFlag === true) {
			return;
		}

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/modifyPromoteActionVersion.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					var resetOfPromoteActionPlanEnabled = result.data.resetOfPromoteActionPlanRequired;
					if (resetOfPromoteActionPlanEnabled === true) {
						BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE,
							SDBP.i18n.text.SIE_HABEN_STAMMDATEN_DER_PLANUNGSVERSION_VERANDERT__DIES_WIRD_DAZU_FUHREN__DASS_DIE_VORHANDENE_BUDGETPLANUNG_UND_ODER_AKTIONSBEDINGUNGEN_GELOSCHT_WERDEN__MOCHTEN_SIE_WIRKLICH_FORTFAHREN_ODER_IHRE_ANDERUNGEN_VERWERFEN_,
							function (button) {
								if (button === 'yes') {
									me.modifyPromoteAction(resetOfPromoteActionPlanEnabled);
								}
							});
					} else {
						vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
						if (v.hasListener('datachanged')) {
							var dataChangedArgs = {
								idName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionId.name,
								idValue: vm.get('promoteActionId'),
								recordState: BC.utils.RecordUtils.recordState.INSERTED
							};
							v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
						}
					}
				} else {
					me.manageErrorFromServer(result);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * If the result of communication with server is not success server can send the localized msg and optionally a name of affected field
	 * then PL attempts to find this field and marks it as invalid + assigns the error msg to it
	 * @param {RequestResponse} result
	 */
	manageErrorFromServer: function (result) {
		if (result.affectedFieldName) {
			var field = this.getView().down('field[isFormField][name=' + result.affectedFieldName + ']');
			if (field) {
				field.markInvalid(result.msg[0]);
			}
		}
	},

	/**
	 * @param {SDBP.planning.monetary.action.PromoteActionConditionOTO} param
	 * @param {Object} validate - contains the error flag used for validation
	 * @returns {SDBP.planning.monetary.action.PromoteActionConditionITO | null}
	 */
	createPromoteActionConditionITO: function (param, validate) {
		/** @type {SDBP.planning.monetary.action.PromoteActionConditionITO | null} */
		var r = null;
		if (param && param.conditionActive === true) {
			r = {};
			r.conditionItemList = BC.utils.RecordUtils.idsOf(param.conditionItemList);
			if (r.conditionItemList.length === 0) {
				validate.errorFlag = true;
			}
		}
		return r;
	},

	onCopy: function () {
		var me = this,
			vm = me.getViewModel();

		SDBP.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					promoteActionId: null,
					promoteActionVersionId: vm.get('promoteActionVersionId'),
					tabMode: BC.utils.BehaviorUtils.modes.create,
					baseDataAction: SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_COPYING.name
				}
			}
		}, me.getView().getPromoteActionDetailConfig()));
	},

	onNewVersionCreate: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				promoteActionId: vm.get('promoteActionId'),
				promoteActionVersionId: null
			};

		vm.set('baseDataAction', SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_VERSION_CREATION.name);
		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/readPromoteActionVersionBaseDataForNewVersion.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.monetary.action.NewPromoteActionVersionBaseDataOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.edit);
					vm.set('promoteActionVersionBaseDataRecord', data);

					vm.set('planningYearModificationPermissionLevel', data.planningYearModificationPermissionLevel);
					vm.set('promoteActionCarBrandModificationPermissionLevel', data.promoteActionCarBrandModificationPermissionLevel);
					vm.set('dataSourceTypeModificationPermissionLevel', data.dataSourceTypeModificationPermissionLevel);
					vm.set('saleTypeModificationPermissionLevel', data.saleTypeModificationPermissionLevel);
					vm.set('promoteActionTypeModificationPermissionLevel', data.promoteActionTypeModificationPermissionLevel);
					vm.set('volumeBasisVersionModificationPermissionLevel', data.volumeBasisVersionModificationPermissionLevel);
					vm.set('validTimePeriodModificationPermissionLevel', data.validTimePeriodModificationPermissionLevel);

					v.fireEvent('reloadVersionGrid', data.promoteActionVersionInfoList);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onVersionCopy: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				promoteActionId: vm.get('promoteActionId'),
				promoteActionVersionId: vm.get('promoteActionVersionId')
			};

		vm.set('baseDataAction', SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_VERSION_COPYING.name);
		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/readPromoteActionVersionBaseDataForNewVersion.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.monetary.action.NewPromoteActionVersionBaseDataOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.edit);
					vm.set('promoteActionVersionBaseDataRecord', data);
					v.fireEvent('reloadVersionGrid', data.promoteActionVersionInfoList);

					vm.set('planningYearModificationPermissionLevel', data.planningYearModificationPermissionLevel);
					vm.set('promoteActionCarBrandModificationPermissionLevel', data.promoteActionCarBrandModificationPermissionLevel);
					vm.set('dataSourceTypeModificationPermissionLevel', data.dataSourceTypeModificationPermissionLevel);
					vm.set('saleTypeModificationPermissionLevel', data.saleTypeModificationPermissionLevel);
					vm.set('promoteActionTypeModificationPermissionLevel', data.promoteActionTypeModificationPermissionLevel);
					vm.set('volumeBasisVersionModificationPermissionLevel', data.volumeBasisVersionModificationPermissionLevel);
					vm.set('validTimePeriodModificationPermissionLevel', data.validTimePeriodModificationPermissionLevel);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	reloadSubTabVersionData: function (selectedRadioEl) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				promoteActionId: vm.get('promoteActionId'),
				promoteActionVersionId: vm.get('baseDataAction') === SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_MODIFICATION.name
					? vm.get('promoteActionVersionId') : null,
				promoteActionTypeId: selectedRadioEl.inputValue
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/readChangedPromoteActionData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.monetary.action.ChangedPromoteActionDataOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('promoteActionBaseDataRecord.dataSourceType', data.dataSourceType);
					vm.set('promoteActionBaseDataRecord.salesType', data.salesType);
					vm.set('promoteActionVersionBaseDataRecord', data.promoteActionVersionBaseData);
					vm.set('volumeBasisVersionModificationPermissionLevel', data.promoteActionVersionBaseData.volumeBasisVersionModificationPermissionLevel);
					vm.set('validTimePeriodModificationPermissionLevel', data.promoteActionVersionBaseData.validTimePeriodModificationPermissionLevel);
					vm.set('dataSourceTypeModificationPermissionLevel', data.dataSourceTypeModificationPermissionLevel);
					vm.set('saleTypeModificationPermissionLevel', data.saleTypeModificationPermissionLevel);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onDataSourceTypeChange: function () {
		var me = this,
			vm = me.getViewModel();

		vm.set('promoteActionVersionBaseDataRecord.volumeBasisVersion', null);
		me.clearConditionMultiselectorsValue();
	},

	onVolumeBasisComboChange: function () {
		this.clearConditionMultiselectorsValue();
	},

	clearConditionMultiselectorsValue: function () {
		var me = this,
			vm = me.getViewModel();

		vm.set('promoteActionVersionBaseDataRecord.carModelCondition', {
			conditionActive: false,
			conditionItemList: [],
			mandatory: vm.get('promoteActionVersionBaseDataRecord.carModelCondition.mandatory'),
			conditionModificationPermissionLevel: vm.get('promoteActionVersionBaseDataRecord.carModelCondition.conditionModificationPermissionLevel')
		});
		vm.set('promoteActionVersionBaseDataRecord.customerCategoryCondition', {
			conditionActive: false,
			conditionItemList: [],
			mandatory: vm.get('promoteActionVersionBaseDataRecord.customerCategoryCondition.mandatory'),
			conditionModificationPermissionLevel: vm.get('promoteActionVersionBaseDataRecord.customerCategoryCondition.conditionModificationPermissionLevel')
		});
		vm.set('promoteActionVersionBaseDataRecord.externalActionCondition', {
			conditionActive: false,
			conditionItemList: [],
			mandatory: vm.get('promoteActionVersionBaseDataRecord.externalActionCondition.mandatory'),
			conditionModificationPermissionLevel: vm.get('promoteActionVersionBaseDataRecord.externalActionCondition.conditionModificationPermissionLevel')
		});
	},

	behaviorPermissionFormulae: function (permission) {
		var behaviors = BC.utils.BehaviorUtils.behaviors;

		if (!Ext.isEmpty(permission.view)) {
			//permission.view = (permission.view.name === behaviors.DISABLED.name) ? behaviors.READ_ONLY : permission.view;
			permission.view = (permission.view.name === behaviors.HIDDEN.name) ? behaviors.HIDDEN : behaviors.READ_ONLY;
		}
		if (!Ext.isEmpty(permission.edit)) {
			permission.edit = (permission.edit.name === behaviors.DISABLED.name) ? behaviors.READ_ONLY : permission.edit;
		}
		if (!Ext.isEmpty(permission.create)) {
			permission.create = (permission.create.name === behaviors.DISABLED.name) ? behaviors.READ_ONLY : permission.create;
		}
		return permission;
	},

	/**
	 * @param {SDBP.planning.monetary.action.PromoteActionConditionOTO} param
	 * @param {Object} validate - contains the error flag used for validation
	 * @returns {SDBP.planning.monetary.action.PromoteActionExternalActionConditionItemITOModel | null}
	 */
	createExternalPromoteActionConditionITO: function (param, validate) {
		var r = null,
			conditionItems = param.conditionItemList,
			conditionItem = null,
			itoData = null,
			conditionItemList = [];

		if (param && param.conditionActive === true) {
			itoData = {};
			for (var i = 0; i < conditionItems.length; i++) {
				conditionItem = conditionItems[i];
				r = {};
				r.externalActionCode = conditionItems[i].externalActionDefinitionCreated === false ? conditionItems[i].text : null;
				r.externalActionDefinitionId = conditionItems[i].externalActionDefinitionCreated === false ? null : conditionItems[i].id
				conditionItemList.push(r);
			}
			if (conditionItems.length === 0) {
				validate.errorFlag = true;
			}
			itoData.conditionItemList = conditionItemList
		}
		return itoData;
	},

	calculateConditionComponentsBehavior: function (val) {
		var conditionModificationPermissionLevel = val.carModelCondition.conditionModificationPermissionLevel,
			checkBoxBehavior, multiselectorBehavior, conditionHidden = false;

		if (conditionModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
			conditionHidden = true;
			checkBoxBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
			multiselectorBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
		} else if (conditionModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
			conditionHidden = false;
			checkBoxBehavior = BC.utils.BehaviorUtils.behaviors.READ_ONLY;
			multiselectorBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
		} else {
			if (!Ext.isEmpty(val.planningYear) && !Ext.isEmpty(val.dataSourceType) && !Ext.isEmpty(val.volumeBasisVersion)) {
				if (val.conditionMode === BC.utils.BehaviorUtils.modes.view) {
					checkBoxBehavior = BC.utils.BehaviorUtils.behaviors.READ_ONLY;
					multiselectorBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				if (val.conditionMode === BC.utils.BehaviorUtils.modes.edit || val.conditionMode === BC.utils.BehaviorUtils.modes.create) {
					checkBoxBehavior = val.carModelCondition.mandatory === true ? BC.utils.BehaviorUtils.behaviors.READ_ONLY : BC.utils.BehaviorUtils.behaviors.ENABLED;
					multiselectorBehavior = val.carModelCondition.conditionActive === true ? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
					if (val.carModelCondition.mandatory === true) {
						multiselectorBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
					}
				}
			} else {
				checkBoxBehavior = BC.utils.BehaviorUtils.behaviors.READ_ONLY;
				multiselectorBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		}

		return { checkBoxBehavior: checkBoxBehavior, multiselectorBehavior: multiselectorBehavior, conditionHidden: conditionHidden };
	}
});
