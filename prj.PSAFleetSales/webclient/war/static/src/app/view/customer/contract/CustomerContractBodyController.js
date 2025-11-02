/**
 * Customer Contract-Body Controller
 *
 * @author petr.darbujan
 * @since 12.04.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractBodyController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerContractBodyController',

	requires: [
		'BC.utils.DateUtils',
		'BC.utils.RequestUtils',
		'Ext.util.HashMap',
		'PSAFS.AppUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'BC.utils.StringUtils',
		'Ext.util.Format',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyDataITOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyITOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusITOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractITOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractStateOTOModel',
		'PSAFS.utils.customer.contract.CustomerContractPeriodManager'
	],

	/**
	 * @private
	 * @type {PSAFS.utils.customer.contract.CustomerContractPeriodManager}
	 */
	periodManager: null,

	/**
	 * @private
	 */
	isRefreshPending: false,

	/**
	 * @private
	 */
	forcedOverrideHashMap: new Ext.util.HashMap(),

	/**
	 * @private
	 */
	newRecordIdPrefix: 'New-',

	/**
	 * @private
	 * @return {PSAFS.utils.customer.contract.CustomerContractPeriodManager}
	 */
	getPeriodCache: function () {
		var me = this,
			vm = this.getViewModel();

		return (this.periodManager)
			? this.periodManager
			: this.periodManager = Ext.create({
				xtype: 'psafsCustomerContractPeriodManager',
				mandantContext: vm.get('mandantContext'),
				viewModel: vm,
				bind: {
					customerContractId: '{customerContractId}',
					tContext: '{tContext}'
					//mandantContext: '{mandantContext}'
				},
				listeners: {
					/** @param {PSAFS.utils.customer.contract.CustomerContractPeriodItem} periodItem */
					select: function (periodItem) {
						if (periodItem) {
							var contractPeriodStore = vm.getStore('contractPeriodStore');
							if (contractPeriodStore.getCount() === 0) {
								contractPeriodStore.removeAll();
								contractPeriodStore.loadData(periodItem.customerContractBonusOTO.availableContractPeriodList);
							}

							vm.set('customerContractBonusMode', periodItem.mode || BC.utils.BehaviorUtils.modes.view);
							vm.set('contractPeriod', periodItem.customerContractBonusOTO.contractPeriod);
							vm.set('contractBonus', periodItem.customerContractBonusOTO);
							vm.getStore('carModelBonusListStore').loadData(periodItem.carModelBonusList);
							vm.getStore('specialBonusStore').loadData(periodItem.specialBonusList);

							vm.set('customerContractPeriodId', periodItem.customerContractBonusOTO.contractPeriod.id);

							//me.onContractBonusSelect.bind(me, arguments)
						}
					}
				}
			});
	},

	onRefresh: function () {
		var vm = this.getViewModel(),
			advertisingSubsidyListStore = this.getStore('advertisingSubsidyListStore'),
			/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
			contractDetail = vm.get('contractDetail'),
			carModelBonusListStore = this.getStore('carModelBonusListStore');

		this.isRefreshPending = true;


		//clean
		this.getPeriodCache().clear();
		this.forcedOverrideHashMap.clear();

		if (contractDetail && advertisingSubsidyListStore && advertisingSubsidyListStore.getCount() > 0) {
			for (var i = 0; i < advertisingSubsidyListStore.getCount(); i++) {
				this.carModelListRemoveColumn(advertisingSubsidyListStore.getAt(i).get(PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata.customerContractAdvertisingSubsidyIdent.name), false);
			}
		}
		vm.set('isPeriodSplit', false);
		vm.getStore('contractPeriodStore').removeAll();
		vm.set('customerContractBonusMode', vm.get('subTabMode'));

		// set new data
		contractDetail = vm.get('customerContractDetail');

		if (contractDetail['dealerChanged']) {
			var contractType = this.lookupReference('contractType');
			contractType.setValue(null);
			contractType.validate();

			vm.set('contractDetail.contractType', null);
			if (this.getStore('contractTypeStore')) {
				this.getStore('contractTypeStore').reset();
			}
			delete this.lookupReference('contractType').lastQuery;   //Deleting the "lastQuery" property forces a requery
		}

		vm.set('contractDetail', contractDetail);

		var advertisingSubsidyList = vm.get('contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyList.name);
		advertisingSubsidyListStore.loadData(advertisingSubsidyList);
		if (contractDetail.advertisingSubsidyList && contractDetail.advertisingSubsidyList.length > 0) {
			for (var j = 0; j < contractDetail.advertisingSubsidyList.length; j++) {
				this.carModelListAddColumn(contractDetail.advertisingSubsidyList[j].customerContractAdvertisingSubsidyIdent, j, false);
			}
		}

		if (contractDetail.customerContractState) {
			vm.getStore('responsibleUserRoleStore').loadRawData(contractDetail.customerContractState.availableResponsibleUserRoleList);
		}

		if (contractDetail) {
			vm.getStore('contractExtensionTypeStore').loadRawData(contractDetail.availableContractExtensionTypeList);
		}

		vm.set('bonusColumnTitle', PSAFS.i18n.keys.customer.contract.grid.BONUS.getText(PSAFS.AppUtils.mandantLocale(vm.get('mandantContext'))) + '</br>' + PSAFS.i18n.text.common.grid.INPERCENTAGE);

		vm.get('contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyList.name);

		/** @type {PSAFS.customer.contract.CustomerContractBonusOTO} */
		var contractBonus = vm.get('contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractBonus.name);

		this.getPeriodCache().add(contractBonus, true);

		var contractStateStore = vm.getStore('contractStateStore');
		if (contractStateStore && Ext.Object.isEmpty(contractStateStore.getProxy().extraParams)) {
			this.resolveContractState(true);
		}

		this.isRefreshPending = false;
	},

	/** Called before the view initializes. This is called before the view's
	 * initComponent method has been called.
	 * @param {Ext.Component} view The view
	 * @protected
	 */
	beforeInit: function (view) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;
		this.permissionFieldNameList = {};
		this.permissionFieldNameList[m.advertisingSubsidy.name] = m.advertisingSubsidyModificationPermissionLevel.name;
		this.permissionFieldNameList[m.bonusComment.name] = m.bonusCommentModificationPermissionLevel.name;
		this.permissionFieldNameList[m.bonus.name] = m.bonusModificationPermissionLevel.name;
		this.permissionFieldNameList[m.carCount.name] = m.carCountModificationPermissionLevel.name;
		this.permissionFieldNameList[m.carModelComment.name] = m.carModelCommentModificationPermissionLevel.name;
		this.permissionFieldNameList[m.discount.name] = m.discountModificationPermissionLevel.name;
		this.permissionFieldNameList[m.actionBonus.name] = m.actionBonusModificationPermissionLevel.name;
		this.permissionFieldNameList[m.actionCode.name] = m.actionCodeModificationPermissionLevel.name;
		this.permissionFieldNameList[m.advertisingSubsidyMap.name] = m.advertisingSubsidyStepsModificationPermissionLevel.name;
		this.callParent([view]);
	},


	/**
	 * @private
	 */
	cleanAdvertisingSubsidyList: function () {
		var store = this.getStore('advertisingSubsidyListStore'),
			count = store.getCount(),
			columnName;

		for (var i = count - 1; i > -1; i--) {
			columnName = store.getAt(i).get(PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata.customerContractAdvertisingSubsidyIdent.name);
			this.carModelListRemoveColumn(columnName, true);
		}
		store.removeAll();
	},

	/**
	 * Adds new column into car model grid, its model, updates grid.store.data and cached periods
	 * @param columnName {String} column identifier
	 * @param columnPosition {Number} column's position in the grid
	 * @param cacheUpdate {Boolean} define whether cached periods should be updated
	 * @private
	 */
	carModelListAddColumn: function (columnName, columnPosition, cacheUpdate) {
		var model = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel,
			grid = this.lookupReference('carModelGrid'),
			store = this.getStore('carModelBonusListStore'),
			column = this.getView().getDynamicAdvertisingSubsidyColumnConfig(columnName, columnPosition);


		//update the model
		model.addFields([{ name: columnName, type: 'float' }]);

		// update existing records in the carModelBonusListStore
		store.each(function (record) {
			record.set(columnName, 0);
			record.commit();
		});

		//update the carModelGrid
		var columnCount = grid.columns.length - 1;
		//grid.getHeaderContainer().insert(columnCount + columnPosition, column);
		grid.getHeaderContainer().add(column);
		grid.reconfigure();
		grid.getView().refresh();


		//cache update
		if (cacheUpdate) {
			this.getPeriodCache().updateColumnInAllPeriods(columnName);
		}
	},

	/**
	 * Removes column from car model grid, its model, updates grid.store.data and cached periods
	 * @param columnName {String} column identifier
	 * @param cacheUpdate {Boolean} define whether cached periods should be updated
	 * @private
	 */
	carModelListRemoveColumn: function (columnName, cacheUpdate) {
		var model = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel,
			grid = this.lookupReference('carModelGrid'),
			column = grid.getHeaderContainer().down('[dataIndex=' + columnName + ']');

		//grid update
		if (column) {
			grid.getHeaderContainer().remove(column);
			grid.getView().refresh();
		}

		model.removeFields([columnName]);

		grid.reconfigure();

		if (cacheUpdate) {
			this.getPeriodCache().removeColumnFromAllPeriods(columnName);
		}
	},

	/**
	 * @return {PSAFS.utils.customer.contract.CustomerContractPeriodItem}
	 */
	createPeriodItemForBackup: function () {
		var vm = this.getViewModel();
		/** @type {PSAFS.utils.customer.contract.CustomerContractPeriodItem} periodItem */
		var r = {};
		r.mode = vm.get('customerContractBonusMode');
		r.customerContractBonusOTO = vm.get('contractBonus');
		r.contractPeriodId = r.customerContractBonusOTO.contractPeriod.id;
		r.carModelBonusList = this.getStore('carModelBonusListStore').getRange();
		r.customerContractConditionCarModelId = vm.get('selectedCarModel') ? vm.get('selectedCarModel').getId() : null;
		r.specialBonusList = this.getStore('specialBonusStore').getRange();

		if (r.contractPeriodId === 'SPLIT') {
			r.isNew = true;
			r.isSplitResult = true;
			r.splitDate = this.getPeriodCache().get(r.contractPeriodId).splitDate;
		}
		if (r.contractPeriodId === 'NEW') {
			r.isNew = true;
			r.isSplitResult = false;
			r.splitDate = null;
		}

		return r;
	},

	/**
	 * @param {Ext.Component} cmp The component the `setMode` was called on
	 * @param {String} mode The new mode
	 */
	onAfterSetMode: function (cmp, mode) {
		/** @type {PSAFS.customer.contract.CustomerContractBonusOTO} */
		var contractBonus;
		var vm = this.getViewModel();
		if (mode === BC.utils.BehaviorUtils.modes.view) {
			vm.set('validationResultType', null);
		}
		if (mode === BC.utils.BehaviorUtils.modes.edit || mode === BC.utils.BehaviorUtils.modes.create)
			contractBonus = vm.get('contractBonus');
		if (contractBonus) {
			this.getPeriodCache().loadNotLoadedPeriods(contractBonus.availableContractPeriodList);
		}
		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			/** @type {PSAFS.customer.contract.CustomerContractDetailOTO} */
			var customerContractDetail = vm.get('customerContractDetail');
			if (customerContractDetail.customerContractStateModificationRequired) {
				vm.set('contractDetail.contractState', null);
				this.resolveResponsibleUserRole(null, false);
			}
		}
		if (mode === BC.utils.BehaviorUtils.modes.create) {
			var ct = this.lookupReference('contractType');
			ct.lastSelection = null;
			ct.lastValue = null;
			ct.lastSelectedRecords = [];
			ct.lastMutatedValue = ''
		}
	},

	/**
	 * Indicates whether at least one from the contract attributes (data since/until and contract type) is empty
	 *
	 * @return <code>true</code> if at least one from the contract attributes is empty; otherwise <code>false</code>
	 * @private
	 */
	isContractAttributeEmpty: function () {
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
		var ccd = this.getViewModel().get('customerContractDetail');

		return Ext.isEmpty(ccd.contractType) || Ext.isEmpty(ccd.validSince) || Ext.isEmpty(ccd.validUntil);
	},

	/**
	 * Resolves contract state component.
	 * @private
	 */
	resolveContractState: function (/*isValid,*/ keepSelectedValue, allowedRefreshMode) {
		var vm = this.getViewModel();
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
		var ccd = this.getViewModel().get('customerContractDetail');

		var contractStateCmp = this.lookupReference('contractState');
		var contractStateProxy = vm.getStore('contractStateStore').getProxy();

		contractStateProxy.extraParams = BC.utils.RequestUtils.encodeRequestParams({
			customerId: ccd.customerId,
			dealerId: ccd.dealerId,
			customerKamSalesAreaId: ccd.customerKamSalesAreaId,
			customerContractId: ccd.customerContractId,
			validSince: ccd.validSince,
			validUntil: ccd.validUntil,
			customerCareType: Ext.isObject(ccd.customerCareType) ? ccd.customerCareType.id : ccd.customerCareType,
			customerContractTypeId: Ext.isObject(ccd.contractType) ? ccd.contractType.id : ccd.contractType,
			advertisingSubsidySupported: ccd.advertisingSubsidy,
			mandantContext: vm.get('mandantContext')
		});

		if (keepSelectedValue !== true) {
			if (!contractStateCmp.isDisabled()) {
				vm.set('contractDetail.contractState', null);
			}
			this.resolveResponsibleUserRole(null, false);
		}
	},

	/**
	 * Resolves responsible user role component.
	 *
	 * @param {PSAFS.customer.contract.CustomerContractStateOTO / PSAFS.modelGen.customer.contract.CustomerContractStateOTOModel} contractStateValue
	 * @param {boolean} keepSelectedValue
	 * @private
	 */
	resolveResponsibleUserRole: function (contractStateValue, keepSelectedValue) {
		var vm = this.getViewModel(),
			mCustomerContractStateOTO = PSAFS.modelGen.customer.contract.CustomerContractStateOTOModel.metadata,
			responsibleUserRoleCmp = this.lookupReference('responsibleUserRole'),
			responsibleUserRoleStore = vm.getStore('responsibleUserRoleStore'),
			contractStateData,
			defaultResponsibleUserRole = null;

		if (Ext.isEmpty(contractStateValue)) {
			responsibleUserRoleStore.removeAll();
		} else {

			contractStateValue = Ext.isArray(contractStateValue) ? contractStateValue[0] : contractStateValue;
			if (contractStateValue.isModel) {
				contractStateData = contractStateValue.get(mCustomerContractStateOTO.availableResponsibleUserRoleList.name);
				defaultResponsibleUserRole = contractStateValue.get(mCustomerContractStateOTO.defaultResponsibleUserRole.name);
			} else {
				contractStateData = contractStateValue.availableResponsibleUserRoleList;
				defaultResponsibleUserRole = contractStateValue.defaultResponsibleUserRole;
			}
			responsibleUserRoleStore.loadRawData(contractStateData);

			if (responsibleUserRoleStore.getCount() > 0) {
				responsibleUserRoleCmp.allowBlank = false;
			} else {
				responsibleUserRoleCmp.allowBlank = true;
				responsibleUserRoleCmp.setValue(null);
			}
		}

		if (!keepSelectedValue) {
			vm.set('contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.responsibleUserRole.name, defaultResponsibleUserRole);
			responsibleUserRoleCmp.setValue(defaultResponsibleUserRole);
		}

		responsibleUserRoleCmp.validate();

	},

	/**
	 * @param {BC.component.form.DateField} validSinceDateField
	 */
	onValidSinceBlur: function (validSinceDateField) {
		var vm = this.getViewModel(),
			validUntilKey = 'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validUntil.name,
			validUntil = vm.get(validUntilKey);

		if (validSinceDateField.isValid() && validSinceDateField.isChanged) {
			if (Ext.isEmpty(validUntil)) {
				validUntil = new Date();
				// 31.12. of the same year
				validUntil.setFullYear(validSinceDateField.getValue().getFullYear(), 11, 31);

				vm.set(validUntilKey, validUntil);
				this.lookupReference('validUntil').isChanged = true;
			}
			this.resolveContractState(!this.isContractAttributeEmpty(), true);
			this.validateCustomerContractAttributes();
		}
	},

	/**
	 * @param {BC.component.form.DateField} dateField
	 */
	onValidUntilBlur: function (dateField) {
		this.resolveContractState(!this.isContractAttributeEmpty());
		this.validateCustomerContractAttributes();
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model} record
	 */
	onContractTypeSelect: function (cmp, record) {
		var vm = this.getViewModel(),
			contractUsageType = (record) ? record.get('contractUsageType') : '';
		if (Ext.isEmpty(record)) {
			return;
		}
		if (cmp.hasFocus) {
			cmp.isChanged = true;
		}
		vm.set('contractDetail.contractUsageType', contractUsageType);
		this.resolveContractState(!this.isContractAttributeEmpty(), true);
		this.validateCustomerContractAttributes();

		this.lookupReference('dealerNumberForCustomer').isAffected = true;
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo "contractState"
	 * @param {String} newValue
	 */
	onContractStateChange: function (combo, newValue) {
		/** @type {PSAFS.customer.contract.CustomerContractStateOTO|null}*/
		var ccs = this.getViewModel().get('contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.customerContractState.name);
		var cs = this.getViewModel().get('contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractState.name);
		// (newValue && cs.highlighted)
		// 	? combo.setFieldStyle('background:#CDE6AD')
		// 	: combo.setFieldStyle('background:white');

		(newValue && cs.highlighted)
			? combo.addCls('active-status-combo')
			: combo.removeCls('active-status-combo');
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo "contractState"
	 * @param {PSAFS.model.customer.contract.CustomerContractStateModel} record
	 */
	onContractStateSelect: function (combo, record) {
		if (this.isRefreshPending) {
			return;
		}
		if (combo.hasFocus) {
			combo.isChanged = true;
		}
		this.validateCustomerContractAttributes();
		this.resolveResponsibleUserRole(record, false);
	},

	/**
	 * Indicates whether at least one from the contract attributes (data since/until and contract
	 * type) is empty
	 *
	 * @return <code>true</code> if at least one from the contract attributes is empty; otherwise
	 *         <code>false</code>
	 */
	isContractAttributeEmpty: function () {
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO} */
		var contractDetail = this.getViewModel().get('contractDetail');

		return Ext.isEmpty(contractDetail.contractType) || Ext.isEmpty(contractDetail.validSince)
			|| Ext.isEmpty(contractDetail.validUntil);
	},


	/** WKZ ====================================================================================== */

	/**
	 * @param {Ext.form.field.Field} checkBox
	 * @param {Object} newValue
	 */
	onAdvertisingSubsidyCheckBoxChange: function (checkBox, newValue) {
		var vm = this.getViewModel();
		if (checkBox.hasFocus) {
			if (newValue === false) {
				vm.set('contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.dealerNumberForCustomer.name, null);
				vm.set('contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.globalAdvertisingSubsidy.name, null);
				this.cleanAdvertisingSubsidyList();
			}
			if (vm.get('contractBonus')) {
				//show/hide default "advertisingSubsidy" column in the contractBonus-grid
				vm.set('contractBonus.' + PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel.metadata.advertisingSubsidySupported.name, newValue);
			}
			this.getPeriodCache().advertisingSubsidy(newValue);

			// resolveAdvertisingSubsidy(checked);
			this.resolveContractState(!this.isContractAttributeEmpty(), true);
			this.validateCustomerContractAttributes();

			vm.notify();
		}
	},

	/**
	 * @param {Ext.form.field.Field} radioGroup
	 * @param {BC.KeyValueOTO} newValue
	 * @param {BC.KeyValueOTO} oldValue
	 */
	onAdvertisingSubsidyTypeChange: function (radioGroup, newValue, oldValue) {
		var c = PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants,
			m = PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata;

		if (radioGroup.containsFocus && oldValue) {
			if (oldValue.id = c.ALL_CAR_MODELS.name) {
				this.getViewModel().set('contractDetail.' + m.globalAdvertisingSubsidy.name, null);
				this.cleanAdvertisingSubsidyList();
			}
			if (oldValue.id = c.APPLICATION_DEPENDENT_STEPS.name) {
				this.cleanAdvertisingSubsidyList();
			}
		}
	},


	/**
	 * Validate contract condition.
	 *
	 * @param {Function} [callback]
	 * @param {Boolean} [forceRunCallback] indicates whether callback function is called if validation runs as the synchronous process.
	 * @return {Boolean} <code>true</code> if validation run synchronous way; otherwise <code>false</code>
	 */
	validateCustomerContractAttributes: function (callback, forceRunCallback) {
		var me = this,
			vm = this.getViewModel(),
			v = this.getView(),
			validSinceCmp = this.lookupReference('validSince'),
			validUntilCmp = this.lookupReference('validUntil'),
			contractStateCmp = this.lookupReference('contractState'),
			contractTypeCmp = this.lookupReference('contractType'),
			params;
		if ((!Ext.isEmpty(validSinceCmp.getValue()) && !Ext.isEmpty(validUntilCmp.getValue()) && !Ext.isEmpty(contractTypeCmp.getValue()))
			&& (validSinceCmp.isChanged || validUntilCmp.isChanged || contractTypeCmp.isChanged || contractStateCmp.isChanged)) {

			if (!validSinceCmp.isValid() || !validUntilCmp.isValid() || !contractTypeCmp.isValid()) {
				return false;
			}

			/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
			var contractDetail = vm.get('contractDetail');

			params = this.createCustomerContractAdvertisingSubsidyDataITO();
			params['customerId'] = contractDetail.customerId;
			params['customerContractId'] = contractDetail.customerContractId;
			params['dealerId'] = contractDetail.dealerId;
			params['customerContractTypeId'] = BC.utils.RecordUtils.idOf(contractDetail.contractType);
			params['customerContractConditionId'] = contractDetail.contractBonus.lastContractPeriodCustomerContractConditionId;
			params['customerContractState'] = BC.utils.RecordUtils.idOf(contractDetail.contractState);
			params['validSince'] = contractDetail.validSince;
			params['validUntil'] = contractDetail.validUntil;
			params.mandantContext = vm.get('mandantContext');

			var restartConditionAttributesCmp = function () {
				validSinceCmp.isChanged = false;
				validUntilCmp.isChanged = false;

				var keepContractStateValue = contractTypeCmp.isChanged && contractStateCmp.isChanged || contractStateCmp.isChanged;

				me.resolveContractState(/*true,*/ keepContractStateValue);
				contractTypeCmp.isChanged = false;
				contractStateCmp.isChanged = false;

			};

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'customer/validateCustomerContractAttributes.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext'),
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {
					/** @type PSAFS.customer.contract.CustomerContractValidationResultOTO*/
					var data = result.data;
					if (result.success) {
						vm.set('validationResultType', data.validationResultType);

						var validateCustomerCallback = function () {
							vm.set('moreCustomerContractConditionsAvailable', data.moreCustomerContractConditionsAvailable);

							if (data.success === true) {
								restartConditionAttributesCmp();
								if (Ext.isFunction(callback)) {
									callback();
								}
							} else {
								if (data.customerContractBonusReloadNecessary === false) {
									BC.utils.MessageUtils.showMsgBox({
										msg: data.message,
										type: BC.utils.MessageUtils.types.INFO
									});

									if (data.validationResultType === PSAFS.EnumMetadata.customer.contract.CustomerContractValidationResultType.constants.NO_CUSTOMER_CONTRACT_CONDITIONS.name) {
										me.lookupReference('conditionInfoBox').setHtml(data.message);
									}
								} else {

									var reloadContractBonusDataFn = function () {

										/**
										 * @param {PSAFS.customer.contract.CustomerContractBonusOTO} contractBonusData
										 */
										var reloadContractBonusCallback = function (contractBonusData) {

											v.setLoading(true);

											// // clear current cache
											me.getPeriodCache().clear();

											vm.set('contractDetail.contractBonus', contractBonusData);
											me.getStore('contractPeriodStore').reset();

											if (contractBonusData.contractPeriod.id === null) {
												contractBonusData.contractPeriod.id = 'NEW'
											}
											me.getStore('contractPeriodStore').loadData([contractBonusData.contractPeriod]);

											me.getPeriodCache().add(contractBonusData, true);
											vm.set('customerContractBonusMode', vm.get('subTabMode'));

											v.setLoading(false);

											if (Ext.isFunction(callback)) {
												callback();
											}
										};

										(Ext.isEmpty(data.assumedCustomerContractBonus))
											? reloadContractBonusCallback(data.customerContractBonus)
											: Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.contract.confirm.msg.ASSUMED_CONTRACT_BONUS,
											function (button) {
												(button === 'yes')
													? reloadContractBonusCallback(data.assumedCustomerContractBonus)
													: reloadContractBonusCallback(data.customerContractBonus);
											});
									};


									if (Ext.isEmpty(data.message)) {
										reloadContractBonusDataFn();
										restartConditionAttributesCmp();
									} else {
										Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, data.message, function (button) {
											if (button === 'yes') {
												reloadContractBonusDataFn();
												restartConditionAttributesCmp();
											}
										});
									}
								}
							}
						}; // EOF: validateCustomerCallback

						vm.set('businessCustomerNumberRequired', data.businessCustomerNumberRequired);
						if (!data.businessCustomerNumberRequired) {
							vm.set('customerContractDetail.businessCustomerNumber', null);
						}

						// show the info msg only once per modification ( data are usually validated more time within the modification)
						if (vm.get('moreCustomerContractConditionsAvailable') === false && data.moreCustomerContractConditionsAvailable === true) {

							Ext.Msg.show({
								title: BC.i18n.text.common.dlg.info.TITLE,
								icon: Ext.MessageBox.INFO,
								type: BC.utils.MessageUtils.types.INFO,
								buttons: Ext.Msg.OK,
								modal: true,
								msg: PSAFS.i18n.text.customer.contract.msg.EXISTSMORECONTRACTPERIOD,
								fn: validateCustomerCallback
							});
						} else {
							validateCustomerCallback();
						}

					}
				})
				.always(v.setLoading.bind(v, false))
				.done();

			return false;
		} else {

			if (forceRunCallback === true && Ext.isFunction(callback)) {
				return callback();
			}
			return true;
		}
	},

	/**
	 *
	 * @param {String} contractPeriodAction see {@link PSAFS.EnumMetadata.customer.CustomerContractPeriodAction}
	 * @param contractPeriodData
	 * @private
	 */
	resolveEditableContractPeriod: function (contractPeriodAction, contractPeriodData) {

		var contractPeriodValue;

		var callback = function () {

			var contractPeriodId = contractPeriodValue[fKeyValueOTO.id.name];
			var currentContractPeriodData = contractPeriodDataCache.getContractPeriodData(contractPeriodId);

			if (Ext.isEmpty(currentContractPeriodData)) {
				resolveContractPeriodActionBehavior(contractPeriodAction, contractPeriodValue);
				return;
			}

			currentContractPeriodData[PSAFS.JsonEnum.customer.CustomerContractPeriodAction.systemName] = contractPeriodAction;
			contractPeriodDataCache.synchronizeContractPeriodData(contractPeriodId, currentContractPeriodData, currentContractPeriodData.dirty);

			resolveContractPeriodActionBehavior(contractPeriodAction, contractPeriodValue);

			if (formPanel.currentMode === BC.CmpConst.modes.types.edit && gridPanel.isVisible()) {
				gridPanel.getStore().fireEvent('refresh');
			}
		};

		if (Ext.isEmpty(contractPeriodData)) {
			contractPeriodValue = contractPeriodCmp.getValue();
		} else {
			contractPeriodValue = contractPeriodData;
		}

		if (PSAFS.EnumMetadata.customer.CustomerContractPeriodAction.SPLIT.name === contractPeriodAction) {
			resolveNewCustomerContractBonus(callback);
		} else if (PSAFS.EnumMetadata.customer.CustomerContractPeriodAction.EDITED.name === contractPeriodAction) {
			callback();
		} else {
			callback();
		}

	},


	/** WKZ ========================================================================================================= */

	/**
	 * Adds new line (at the end) into advertisingSubsidyListStore
	 * where the "applicationFrom" field is pre-filled with a "applicationTo" value from last record increased by one.
	 * If store is empty a default "applicationTo" value is 1.
	 * When a lastRecord.applicationTo value is empty then it is populated with lastRecord.applicationFrom automatically
	 */
	onNewStepWKZ: function () {
		var store = this.getStore('advertisingSubsidyListStore'),
			lastRecord = store.getAt(store.getCount() - 1),
			/** @type {PSAFS.customer.contract.CustomerContractAdvertisingSubsidyOTO} */
			newRecordData = {}, newRecord,
			m = PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata;

		if (lastRecord && !lastRecord.get(m.applicationTo.name)) {
			lastRecord.set(m.applicationTo.name, lastRecord.get(m.applicationFrom.name))
		}
		newRecordData.customerContractAdvertisingSubsidyId = null;
		newRecordData.customerContractAdvertisingSubsidyIdent = '' + new Date().getTime();
		newRecordData.applicationFrom = (lastRecord)
			? lastRecord.get(m.applicationTo.name) + 1
			: 1;
		newRecord = store.getModel().create(newRecordData);
		store.add(newRecord);
		this.getViewModel().set('wkzGridSelection', newRecord);

		this.carModelListAddColumn(newRecordData.customerContractAdvertisingSubsidyIdent, store.getCount() - 1, true);
	},

	/**
	 * Removes a selected line from advertisingSubsidyListStore
	 * and if exists next-record after the selected record then
	 * the "applicationFrom" value of next-record is updated automatically to previous-record.applicationTo + 1.
	 */
	onDeleteStepWKZ: function () {
		var me = this,
			vm = this.getViewModel(),
			selection = vm.get('wkzGridSelection'),
			store = vm.getStore('advertisingSubsidyListStore'),
			index = (selection) ? store.indexOf(selection) : null,
			m = PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata;

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				var record;
				if (choice === 'yes') {
					if (selection) {
						store.remove(selection);
						me.carModelListRemoveColumn(selection.get(PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata.customerContractAdvertisingSubsidyIdent.name), true);
						record = store.getAt(index);
						if (index > 0 && record) {
							record.set(m.applicationFrom.name, store.getAt(index - 1).get(m.applicationTo.name) + 1);
						}
					}
				}
			});
	},

	/**
	 */
	onBeforeWKZCellEdit: function (editor, e) {
		var vm = this.getViewModel(),
			m = PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata,
			/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
			contractDetail = vm.get('contractDetail');

		if (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.view
			|| !BC.utils.BehaviorUtils.isEnabled(contractDetail.advertisingSubsidyDataModificationPermissionLevel)) {
			return false;
		}
		if (e.column.dataIndex === m.applicationFrom.name) {
			if (this.getStore('advertisingSubsidyListStore').indexOf(e.record) > 0) {
				return false;
			}
		}
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} e
	 */
	onWKZCellEdit: function (editor, e) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata,
			columnName;
		if (e.column.dataIndex === m.advertisingSubsidy.name) {
			columnName = e.record.get(m.customerContractAdvertisingSubsidyIdent.name);
			this.setValueToColumn(columnName, e.value, null, true);
		}
		if (e.column.dataIndex === m.applicationTo.name) {
			this.fixWKZColumnApplicationTo(e.record, e.value);
		}
	},

	fixWKZColumnApplicationTo: function (record, applicationToValue) {
		var store = this.getStore('advertisingSubsidyListStore'),
			index = store.indexOf(record) + 1,
			c = store.count(),
			r, v = applicationToValue + 1,
			m = PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata;

		for (var i = index; i < c; i++) {
			r = store.getAt(i);
			r.set(m.applicationFrom.name, v);
			if (r.get(m.applicationTo.name) >= v) {
				break;
			}
			r.set(m.applicationTo.name, v);
			v++;
		}
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} e
	 */
	onValidateWKZCellEdit: function (editor, e) {
		var record = e.record;
		var value = e.value;

		return this.resolveAdvertisingSubsidyStepEditing(e.column.dataIndex, function () {
			record.set(e.column.dataIndex, value);
		});
	},

	/**
	 *
	 * @param ident - column's dataIndex
	 * @param {Function} callBack
	 * @return {boolean}
	 * @private
	 */
	resolveAdvertisingSubsidyStepEditing: function (ident, callBack) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata,
			me = this,
			store = this.getStore('advertisingSubsidyListStore'),
			record = store.findRecord(m.customerContractAdvertisingSubsidyIdent.name, ident),
			forcedOverride;

		if (Ext.isEmpty(record)) {
			return true;
		}

		forcedOverride = this.forcedOverrideHashMap.get(ident);

		var exportedCarCount = record.get(m.exportedCarCount.name);
		if (!exportedCarCount || exportedCarCount === 0 || forcedOverride === true) {
			return true;
		} else {
			BC.Msg.confirm(
				BC.i18n.text.common.dlg.confirm.TITLE,
				Ext.String.format(
					PSAFS.i18n.keys.customer.contract.confirm.msg.APPLICATIONS_FOR_ADVERTISING_SUBSIDY_ALREADY_EXPORTED.getText(PSAFS.AppUtils.mandantLocale(this.getViewModel().get('mandantContext'))),
					exportedCarCount),
				function (button) {
					if (button === 'yes') {
						me.forcedOverrideHashMap.add(ident, true);
						if (Ext.isFunction(callBack)) {
							callBack();
						}
					}
				});
		}
		return false;
	},

	/**
	 * Resolves a confirmation for overlapped contract bonus
	 *
	 * @param {Function} confirmedCallback the callback which is calling after confirmation
	 * @param {Function} [refusedCallback] the callback which is calling if the dialog hasn't been
	 *          confirmed
	 *
	 * @return {Boolean} <code>true</code> if the confirmation has been resolved; otherwise
	 *         <code>false</code>
	 */
	resolveContractBonusCarApplicationOverlapping: function (confirmedCallback, refusedCallback) {
		var me = this,
			contractPeriod = this.getViewModel().get('contractPeriod'),
			contractPeriodId = BC.utils.RecordUtils.idOf(contractPeriod),
			forcedOverride = this.forcedOverrideHashMap.get(contractPeriodId);

		if (forcedOverride === true) {
			return true;
		}

		Ext.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.customer.contract.confirm.msg.CONFLICT_WITH_CAR_APPLICATION,
			function (button) {
				if (button === 'yes') {
					me.forcedOverrideHashMap.add(contractPeriodId, true);
					if (Ext.isFunction(confirmedCallback)) {
						confirmedCallback();
					}
				} else {
					if (Ext.isFunction(refusedCallback)) {
						refusedCallback();
					}
				}
			});

		return false;
	},

	/**
	 * Set columns of the advertising subsidy
	 * @param {string} fieldName
	 * @param {string|number} newValue
	 * @param {string} permissionFieldName
	 * @param {boolean} updateCache
	 * @param {Object} [cmp]
	 * @private
	 */
	setValueToColumn: function (fieldName, newValue, permissionFieldName, updateCache, cmp) {
		//BC.util.GeneralUtils.doWithSuspendedLayouts(function () {
		var store = this.getStore('carModelBonusListStore');

		store.each(
			/** @param {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} record*/
			function (record) {
				if (permissionFieldName && record.get(permissionFieldName) !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					return;
				}
				record.set(fieldName, newValue);
			});

		if (updateCache) {
			this.getPeriodCache().updateColumnInAllPeriods(fieldName, newValue);
		}

		if (Ext.isObject(cmp) && cmp.isVisible()) {
			store.fireEvent('refresh');
		}

		//});
	},

	/**
	 *
	 */
	resolvePermissionFieldName: function (valueFieldName) {
		var store;
		if (Ext.isEmpty(valueFieldName)) {
			return;
		}

		if (!Ext.isEmpty(this.permissionFieldNameList[valueFieldName])) {
			return this.permissionFieldNameList[valueFieldName];
		}

		store = this.getStore('advertisingSubsidyListStore');
		for (var index = 0; index < store.count(); index++) {
			if (valueFieldName === store.getAt(index).get(PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata.customerContractAdvertisingSubsidyIdent.name)) {
				return this.permissionFieldNameList[PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata.advertisingSubsidyMap.name];
			}
		}
		return null;
	},

	wkzColumnRenderer: function (value, metaData, record) {
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
		var contractDetail = this.getViewModel().get('contractDetail');

		if (BC.utils.BehaviorUtils.isEnabled(contractDetail.advertisingSubsidyDataModificationPermissionLevel)) {
			metaData.tdCls += ' bc-editable-cell'; // Add the "cellEditing" style to the cell
		}
		return value;
	},

	wkzApplicationFromRenderer: function (value, metaData, record) {
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
		var contractDetail = this.getViewModel().get('contractDetail');

		if (BC.utils.BehaviorUtils.isEnabled(contractDetail.advertisingSubsidyDataModificationPermissionLevel)
			&& this.getStore('advertisingSubsidyListStore').indexOf(record) === 0) {
			metaData.tdCls += ' bc-editable-cell'; // Add the "cellEditing" style to the cell
		}
		return value;
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onWKZApplicationToFieldChange: function (component, newValue, oldValue) {
		var vm = this.getViewModel();
		if (vm.isViewMode()) {
			return;
		}

	},

	/**
	 * @param {Ext.form.field.Radio} radio
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onCustomerContractAdvertisingSubsidyTypeChange: function (radio, newValue, oldValue) {

		// resolveColumnsHeaders(newValue);
		//
		// if (Ext.getCmp(customerContractAdvertisingSubsidyType.PERCENTAGE.name + idSufix).hasFocus || cmp.hasFocus) {
		// 	resetAdvertisingSubsidyColumnsValue();
		// 	Ext.getCmp(fCustomerContractDetailOTO.globalAdvertisingSubsidy.name + idSufix).setValue(null);
		// }

	},

	/**
	 * @param {BC.component.form.NumberField} numberField
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onGlobalAdvertisingSubsidyChange: function (numberField, newValue, oldValue) {
		var store;
		if (numberField.hasFocus) {
			store = this.getStore('carModelBonusListStore');
			store.each(
				/** @param {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} record*/
				function (record) {
					record.set(PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata.advertisingSubsidy.name, newValue);
				});
		}
	},


	/**
	 * @private
	 * @returns {PSAFS.customer.contract.CustomerContractAdvertisingSubsidyDataITO}
	 */
	createCustomerContractAdvertisingSubsidyDataITO: function () {
		var vm = this.getViewModel();
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO} */
		var contractDetail = vm.get('contractDetail');
		/** @type {PSAFS.customer.contract.CustomerContractAdvertisingSubsidyDataITO} */
		var r = {};

		r.advertisingSubsidy = contractDetail.advertisingSubsidy;
		r.advertisingSubsidyAssignmentType = contractDetail.advertisingSubsidyAssignmentType;
		//.getValue()[fCustomerContractDetailOTO.advertisingSubsidyAssignmentType.name]

		r.advertisingSubsidyList = this.createAdvertisingSubsidyList();

		r.advertisingSubsidyType = contractDetail.advertisingSubsidyType;
		//.getValue()[fCustomerContractDetailOTO.advertisingSubsidyType.name];

		r.dealerNumberForCustomer = contractDetail.dealerNumberForCustomer;
		r.globalAdvertisingSubsidy = contractDetail.globalAdvertisingSubsidy;

		BC.utils.RecordUtils.validateByMetadata(r, PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyDataITOModel.metadata)
		return r;
	},

	/**
	 *
	 * @returns {PSAFS.customer.contract.CustomerContractAdvertisingSubsidyITO[]}
	 */
	createAdvertisingSubsidyList: function () {
		//var data = [];
		//var records = advertisingSubsidyListStore.getAllRecordData();
		var records = this.getStore('advertisingSubsidyListStore').getSimpleDataArray();
		return records;

		// var fCustomerContractAdvertisingSubsidyITO = PSAFS.JsonTO.customer.contract.CustomerContractAdvertisingSubsidyITO.fields;
		// for (var index = 0; index < records.length; index++) {
		// 	var values = {};
		// 	var record = records[index];
		//
		// 	values[fCustomerContractAdvertisingSubsidyITO.advertisingSubsidy.name] = record[fCustomerContractAdvertisingSubsidyOTO.advertisingSubsidy.name];
		// 	values[fCustomerContractAdvertisingSubsidyITO.applicationFrom.name] = record[fCustomerContractAdvertisingSubsidyOTO.applicationFrom.name];
		// 	values[fCustomerContractAdvertisingSubsidyITO.applicationTo.name] = record[fCustomerContractAdvertisingSubsidyOTO.applicationTo.name];
		// 	values[fCustomerContractAdvertisingSubsidyITO.customerContractAdvertisingSubsidyId.name] = record[fCustomerContractAdvertisingSubsidyOTO.customerContractAdvertisingSubsidyId.name];
		// 	values[fCustomerContractAdvertisingSubsidyITO.customerContractAdvertisingSubsidyIdent.name] = record[fCustomerContractAdvertisingSubsidyOTO.customerContractAdvertisingSubsidyIdent.name];
		//
		// 	data.push(values);
		//
		// }
		//
		// return data;
	},

	/* REPORTS ================================================================================================ */

	onAppendix1ReportClick: function () {
		this.generateAndDownloadCustomerContractDocument('customer/generateCustomerContractAppendix1Report.json');
	},

	onAppendixAReportClick: function () {
		this.generateAndDownloadCustomerContractDocument('customer/generateCustomerContractAppendixAReport.json');
	},

	onAppendixBReportClick: function () {
		this.generateAndDownloadCustomerContractDocument('customer/generateCustomerContractAppendixBReport.json');
	},

	onReportClick: function () {
		this.generateAndDownloadCustomerContractDocument('customer/generateCustomerContractReport.json');
	},

	onBonusReportClick: function () {
		this.generateAndDownloadCustomerContractDocument('customer/generateCustomerContractBonusReport.json');
	},

	onFleetCertificateReportClick: function () {
		this.generateAndDownloadCustomerContractDocument('customer/generateCustomerContractFleetCertificateReport.json');
	},

	/**
	 * Sends request to server with params: customerContractId, mandantContext
	 * @private
	 * @param {string} url - e.g. 'customer/generateReport.json'
	 */
	generateAndDownloadCustomerContractDocument: function (url) {
		var vm = this.getViewModel();

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			tContext: vm.get('tContext'),
			context: { mandantContext: vm.get('mandantContext') },
			requestConfig: {
				url: url,
				params: {
					customerContractId: vm.get('customerContractId'),
					mandantContext: vm.get('mandantContext')
				}
			}
		}, true);
	},

	onPeriodEdit: function () {
		this.getViewModel().set('customerContractBonusMode', BC.utils.BehaviorUtils.modes.edit);
	},

	// /**
	//  * Removes one carModel-record from the list
	//  */
	// onPeriodCarModelDelete: function () {
	// 	var vm = this.getViewModel(),
	// 		carModelBonusListStore = vm.getStore('carModelBonusListStore'),
	// 		selectedCarModel = vm.get('selectedCarModel');
	//
	// 	if (selectedCarModel) {
	// 		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, PSAFS.i18n.text.news.confirm.msg.DELETENEWS,
	// 			function (choice) {
	// 				if (choice === 'yes') {
	// 					carModelBonusListStore.remove(selectedCarModel);
	// 					vm.set('selectedCarModel', null);
	// 				}
	// 			}
	// 		);
	// 	}
	// },

	/**
	 * Handler for adding of custome "period-car-model" - related only to one customer contract
	 */
	onCustomCarModelAdd: function () {
		this.openCustomCarModelDialog(BC.utils.BehaviorUtils.modes.create, null, null);
	},

	/**
	 * Handler for modification of custom "customer-contract-car-model" - related only to one customer contract
	 */
	onCustomCarModelEdit: function () {
		var vm = this.getViewModel(),
			/** @type {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} */
			periodCarModel = vm.get('selectedCarModel'),
			m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;

		this.openCustomCarModelDialog(
			BC.utils.BehaviorUtils.modes.edit,
			periodCarModel.get(m.customerContractConditionCarModelId.name),
			periodCarModel.get('carModelOTO')  //PL local field
		);
	},

	/**
	 * @param {String} mode - item of {@link BC.utils.BehaviorUtils.modes}
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {PSAFS.admin.CarModelITO} carModelITO
	 */
	onCustomCarModelDialogSave: function (mode, carModelOTO, carModelITO) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} */
			periodCarModel = vm.get('selectedCarModel'),
			m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			this.addPeriodCarModel(carModelOTO, carModelITO);
		} else {
			periodCarModel.set(m.carModelName.name, carModelOTO.carModelName);
			periodCarModel.set('carModelITO', carModelITO);
			periodCarModel.set('carModelOTO', carModelOTO);
		}

	},

	/**
	 * Adds/Creates a new custom "customer-contract-car-model" related only to one customer contract
	 * New line in condition-period-grid
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {PSAFS.admin.CarModelITO} carModelITO
	 */
	addPeriodCarModel: function (carModelOTO, carModelITO) {
		var me = this,
			vm = this.getViewModel(),
			v = this.getView(),
			params = this.createCustomerContractAdvertisingSubsidyDataITO(),
			contractPeriod = vm.get('contractPeriod');
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO} */
		var contractDetail = vm.get('contractDetail');

		if (carModelITO) {
			Ext.apply(params, carModelITO);
		}

		params['customerContractId'] = contractDetail.customerContractId;
		params['customerContractPeriodId'] = this.getPeriodId(contractPeriod);
		params['customerContractConditionId'] = vm.get('contractBonus.customerContractConditionId');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/createNewCarModelRecord.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/** @type {PSAFS.customer.contract.CustomerContractCarModelBonusOTO} data */
					var data = result.data;
					/** @type {Ext.data.Store} carModelBonusListStore */
					var carModelBonusListStore;

					if (result.success && data) {
						carModelBonusListStore = vm.getStore('carModelBonusListStore');

						//Hack with ID: BL do not provide id = we need to assign unique value (store has to have unique IDs)
						//that will be later changed to null (creation of ITO)
						data.customerContractConditionCarModelId = me.newRecordIdPrefix + new Date().getTime();

						if (carModelITO) {
							data['carModelITO'] = carModelITO;
						}
						if (carModelOTO) {
							data['carModelOTO'] = carModelOTO;
						}

						var newRecord = carModelBonusListStore.add(data);
						if (Ext.isArray(newRecord) && newRecord.length === 1) {
							vm.set('selectedCarModel', newRecord[0]);
						}
					}
				}
			)
			.always(v.setLoading.bind(v, false))
			.done();
	},

	carModelNameRenderer: function (value, metaData, record) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;
		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.carModelModificationPermissionLevel.name))) {
			metaData.tdCls += ' bc-editable-cell';
		}
		var carModelType = record.get(PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata.carModelType.name);
		return (BC.utils.RecordUtils.idOf(carModelType) === PSAFS.EnumMetadata.car.CarModelType.constants.CUSTOM.name)
			? '<i>' + value + '</i>'
			: value;
	},

	carModelCommentRenderer: function (value, metaData, record) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;
		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.carModelCommentModificationPermissionLevel.name))) {
			metaData.tdCls += ' bc-editable-cell';
		}
		return value;
	},

	carCountRenderer: function (value, metaData, record) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;
		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.carCountModificationPermissionLevel.name))) {
			metaData.tdCls += ' bc-editable-cell';
		}
		return value;
	},

	/**
	 * @param {Object} value
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} record
	 */
	carDiscountRenderer: function (value, metaData, record) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata,
			carCountRequired = record.get(m.carCountRequired.name);

		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.discountModificationPermissionLevel.name)) &&
			(carCountRequired === false || (carCountRequired === true && record.get(m.carCount.name) > 0))) {
			metaData.tdCls += ' bc-editable-cell';
		}
		this.updateCellMetadataForDiscountAndBonus(value, metaData, record);

		return (value && metaData.column.format)
			? Ext.util.Format.number(value, metaData.column.format)
			: value;
	},

	/**
	 * @param {Object} value
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} record
	 */
	carBonusRenderer: function (value, metaData, record) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata,
			carCountRequired = record.get(m.carCountRequired.name);

		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.bonusModificationPermissionLevel.name)) &&
			record.get(m.discount.name) > 0 && (carCountRequired === false || (carCountRequired === true && record.get(m.carCount.name) > 0))) {
			metaData.tdCls += ' bc-editable-cell';
		}

		this.updateCellMetadataForDiscountAndBonus(value, metaData, record);

		return (value && metaData.column.format)
			? Ext.util.Format.number(value, metaData.column.format)
			: value;
	},


	/**
	 * @param {Object} value
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} record
	 * @private
	 */
	updateCellMetadataForDiscountAndBonus: function (value, metaData, record) {
		var carBonusApplicationApplied = record.get(PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata.carBonusApplicationApplied.name);

		if (carBonusApplicationApplied) {
			metaData.tdCls += ' carBonusApplicationApplied';
		}
	},

	/**
	 * @param {Object} value
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} record
	 */
	carBonusCommentRenderer: function (value, metaData, record) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;
		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.bonusCommentModificationPermissionLevel.name))) {
			metaData.tdCls += ' bc-editable-cell';
		}
		return value;
	},

	/**
	 * @param {Object} value
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} record
	 */
	carActionBonusCommentRenderer: function (value, metaData, record) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;
		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.actionBonusModificationPermissionLevel.name))) {
			metaData.tdCls += ' bc-editable-cell';
		}
		return (value && metaData.column.format)
			? Ext.util.Format.number(value, metaData.column.format)
			: value;
	},

	/**
	 * @param {Object} value
	 * @param {Object} metaData
	 */
	carAdvertisingSubsidyRenderer: function (value, metaData) {
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
		var contractDetail = this.getViewModel().get('contractDetail');
		if (contractDetail && BC.utils.BehaviorUtils.isEnabled(contractDetail.advertisingSubsidyDataModificationPermissionLevel)) {
			metaData.tdCls += ' bc-editable-cell';
		}
		return (value && metaData.column.format)
			? Ext.util.Format.number(value, metaData.column.format)
			: value;
	},

	carAdvertisingSubsidyStepCommentRenderer: function (value, metaData, record) {
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
		var contractDetail = this.getViewModel().get('contractDetail');
		if (contractDetail && BC.utils.BehaviorUtils.isEnabled(contractDetail.advertisingSubsidyDataModificationPermissionLevel)) {
			metaData.tdCls += ' bc-editable-cell';
		}
		return value;
	},

	/**
	 * @param {Object} value
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel} record
	 */
	carActionCodeCommentRenderer: function (value, metaData, record) {
		var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;
		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.actionCodeModificationPermissionLevel.name))) {
			metaData.tdCls += ' bc-editable-cell';
		}
		return value;
	},

	/**
	 *
	 * @param {BC.component.form.DisplayField} displayfield
	 * @param {Number} displayfield
	 */
	totalPaidApplicationCountRenderer: function (value, displayfield) {
		var v = this.getView(),
			vm = this.getViewModel(),
			/** @type {PSAFS.customer.contract.CustomerContractBonusOTO} */
			contractBonus = this.getViewModel().get('contractBonus'),
			r = value || 0;

		if (contractBonus && BC.utils.BehaviorUtils.isEnabled(contractBonus.viewCarBonusApplicationListPermissionLevel)) {
			r = BC.utils.LinkUtils.generateLink(value, function () {
				/** @type {PSAFS.customer.contract.CustomerContractDetailOTO|null} */
				var contractDetail = vm.get('contractDetail');
				if (v.hasListener('carbonuslist')) {
					v.fireEvent('carbonuslist', contractDetail.validSince, contractDetail.validUntil);
				}
			});
		}

		return r;
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model|Ext.data.Model[]} record
	 */
	onContractPeriodSelect: function (combo, record) {
		var vm = this.getViewModel(),
			customerContractBonusMode = vm.get('customerContractBonusMode');
		if (!combo.hasFocus || !Ext.isObject(record)) return;

		if (customerContractBonusMode !== BC.utils.BehaviorUtils.modes.view) {
			var periodItem = this.createPeriodItemForBackup();
			this.getPeriodCache().backupPeriod(periodItem);
		}

		vm.set('customerContractPeriodId', record.getId());
		this.getPeriodCache().select(record.getId());
	},

	onAssignCarModelDlgShow: function () {
		var v = this.getView();

		if (v.lookupReference('carModelCombo')) {
			v.lookupReference('carModelCombo').lastQuery = null;
		}
	},

	/**
	 * @return {PSAFS.customer.contract.NewCustomerContractITO}
	 */
	createNewCustomerContractITO: function () {
		/** @type {PSAFS.customer.contract.NewCustomerContractITO} */
		var r = this.createCustomerContractITO();
		r.customerId = this.getViewModel().get('customerId');
		return r;
	},

	/**
	 * @return {PSAFS.customer.contract.ChangedCustomerContractITO}
	 */
	createChangedCustomerContractITO: function () {
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO|null} */
		var contractDetail = this.getViewModel().get('contractDetail');

		/** @type {PSAFS.customer.contract.ChangedCustomerContractITO} */
		var r = this.createCustomerContractITO();
		var customerContractId = this.getViewModel().get('customerContractId');
		r.customerContractId = customerContractId;
		r.changeTimestamp = contractDetail.changeTimestamp;

		return r;
	},

	/**
	 * @return {PSAFS.customer.contract.CustomerContractITO}
	 */
	createCustomerContractITO: function () {
		var vm = this.getViewModel();
		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO|null} */
		var contractDetail = vm.get('contractDetail');
		/** @type {PSAFS.utils.customer.contract.CustomerContractPeriodItem} item*/
		var periodItem;

		if (vm.get('customerContractBonusMode') !== BC.utils.BehaviorUtils.modes.view) {
			periodItem = this.createPeriodItemForBackup();
			if (periodItem.contractPeriodId === 'SPLIT') {
				periodItem.splitDate = this.getPeriodCache().get(periodItem.contractPeriodId).splitDate;
			}
			this.getPeriodCache().backupPeriod(periodItem);
		}

		/** @type {PSAFS.customer.contract.CustomerContractITO} */
		var r = BC.utils.RecordUtils.getByTOMetadata(
			vm.get('contractDetail'),
			PSAFS.modelGen.customer.contract.CustomerContractITOModel.metadata,
			true
		);

		if (r.advertisingSubsidy !== true) {
			r.advertisingSubsidyType = null;
			r.advertisingSubsidyAssignmentType = null;
			r.advertisingSubsidyList = null;
		} else {
			if (r.advertisingSubsidyAssignmentType === PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name) {
				r.advertisingSubsidyList = this.createCustomerContractAdvertisingSubsidyList();
			} else {
				r.advertisingSubsidyList = null;
			}
		}

		r.contractTypeId = contractDetail.contractType.isModel
			? contractDetail.contractType.getId()
			: contractDetail.contractType.id;

		r.contractBonusList = this.createCustomerContractBonusITOList();
		r['mandantContext'] = vm.get('mandantContext');

		return r;
	},


	/**
	 * @return {PSAFS.customer.contract.CustomerContractAdvertisingSubsidyITO[]}
	 */
	createCustomerContractAdvertisingSubsidyList: function () {
		var store = this.getStore('advertisingSubsidyListStore'),
			r = [];

		for (var i = 0; i < store.count(); i++) {
			r.push(
				BC.utils.RecordUtils.getByTOMetadata(
					store.getAt(i),
					PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyITOModel.metadata,
					true
				)
			);
		}
		return r;
	},

	/**
	 * @return {PSAFS.customer.contract.CustomerContractBonusITO[]}
	 */
	createCustomerContractBonusITOList: function () {
		var me = this;

		/**@type {PSAFS.customer.contract.CustomerContractBonusITO[]} */
		var r = [];

		this.getPeriodCache().periodCache.each(
			/** @param {PSAFS.utils.customer.contract.CustomerContractPeriodItem} periodItem */
			function (periodItem) {
				if (periodItem.mode !== BC.utils.BehaviorUtils.modes.view) {
					r.push(me.createCustomerContractBonusITO(periodItem.contractPeriodId));
				}
			}, me);

		return r;
	},

	/**
	 * Note: For the period split the data are taken from run time values (stotes)
	 *
	 * @param {String} periodId
	 * @param {Date} [periodSplitDate]
	 * @return {PSAFS.customer.contract.CustomerContractBonusITO}
	 */
	createCustomerContractBonusITO: function (periodId, periodSplitDate) {
		/**@type {PSAFS.customer.contract.CustomerContractBonusITO} */
		var r = {};

		/**@type {PSAFS.utils.customer.contract.CustomerContractPeriodItem} */
		var periodItem = this.getPeriodCache().get(periodId);

		r.carModelBonusList = (periodSplitDate)
			? this.createCustomerContractCarModelBonusITOs()
			: this.createCustomerContractCarModelBonusITOs(periodItem);
		r.customerContractConditionId = periodItem.customerContractBonusOTO.customerContractConditionId;
		r.customerContractPeriodId = this.getPeriodId(periodItem.contractPeriodId);
		r.customerContractSpecialBonusList = BC.utils.RecordUtils.idsOf(periodItem.specialBonusList.filter(function (specialBonus) {
			return specialBonus.get ? specialBonus.get('used') : specialBonus.used
		}));
		r.newContractPeriodStartDate = periodSplitDate || periodItem.splitDate || null;

		return r;
	},

	createAdvertisingSubsidyMap: function () {
		var store = this.getStore('advertisingSubsidyListStore'),
			r = [];

		for (var i = 0; i < store.count(); i++) {
			r.push(store.getAt(i).get(PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyITOModel.metadata.customerContractAdvertisingSubsidyIdent.name));
		}
		return r;
	},


	/**
	 * @param {PSAFS.utils.customer.contract.CustomerContractPeriodItem} [periodItem]
	 * @return {PSAFS.customer.contract.CustomerContractCarModelBonusITO[]}
	 */
	createCustomerContractCarModelBonusITOs: function (periodItem) {
		var me = this,
			carModelBonusListStore,
			advertisingSubsidyMap = this.createAdvertisingSubsidyMap(),
			record, c, r = [];

		/** @type {PSAFS.customer.contract.CustomerContractCarModelBonusITO} */
		var item;

		/**
		 *
		 * @param {PSAFS.customer.contract.CustomerContractCarModelBonusITO} ito
		 * @param record
		 */
		var addSubsidySteps = function (ito, record) {
			if (!Ext.isEmpty(advertisingSubsidyMap)) {
				ito.advertisingSubsidyMap = {};
				for (var k = 0; k < advertisingSubsidyMap.length; k++) {
					ito.advertisingSubsidyMap[advertisingSubsidyMap[k]] = record.get(advertisingSubsidyMap[k]);
				}
			}
		};

		if (periodItem) {
			c = periodItem.carModelBonusList.length;
			for (var i = 0; i < c; i++) {
				record = periodItem.carModelBonusList[i];
				item = BC.utils.RecordUtils.getByTOMetadata(
					record,
					PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusITOModel.metadata
				);
				item.customCarModel = record.get('carModelITO') || null;

				//new carModels hack: new carModels have a tmp-ID that has to converted to null for BL
				//(because record-id has to be unique in a store)
				if (item.customerContractConditionCarModelId &&
					BC.utils.StringUtils.startsWith(item.customerContractConditionCarModelId, me.newRecordIdPrefix)) {
					item.newCustomCarModelIdent = item.customerContractConditionCarModelId;
					item.customerContractConditionCarModelId = null;
				}

				addSubsidySteps(item, record);
				r.push(item);
			}

		} else {
			carModelBonusListStore = this.getStore('carModelBonusListStore');
			c = carModelBonusListStore.count();
			for (var j = 0; j < c; j++) {
				record = carModelBonusListStore.getAt(j);
				item = BC.utils.RecordUtils.getByTOMetadata(
					record,
					PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusITOModel.metadata,
					true
				);
				item.customCarModel = record.get('carModelITO') || null;

				//new carModels hack: new carModels have a tmp-ID that has to converted to null for BL
				//(because record-id has to be unique in a store)
				if (item.customerContractConditionCarModelId &&
					BC.utils.StringUtils.startsWith(item.customerContractConditionCarModelId, me.newRecordIdPrefix)) {
					item.newCustomCarModelIdent = item.customerContractConditionCarModelId;
					item.customerContractConditionCarModelId = null;
				}

				addSubsidySteps(item, record);
				r.push(item);
			}
		}
		return r;
	},


	/**
	 * Validates car module list
	 *
	 * @return {Boolean|String} <code>false</code> if car module list is valid - no errors; otherwise returns message describing a problem
	 * @private
	 */
	validateCarModelBonusListErrors: function () {
		var carModelBonusListStore = this.getStore('carModelBonusListStore'),
			advertisingSubsidyListStore = this.getStore('advertisingSubsidyListStore'),
			contractDetail = this.getViewModel().get('contractDetail'),
			mCarModel = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata,
			mSubsidy = PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata,
			record;


		if (carModelBonusListStore.count() === 0) {
			return false;    //nothing to validate, = no errors
		}

		for (var i = 0; i < carModelBonusListStore.count(); i++) {
			record = carModelBonusListStore.getAt(i);

			if (Ext.isEmpty(record.get(mCarModel.carModelName.name))) {
				return PSAFS.i18n.text.customer.contract.msg.CARMODELNAMEISMISSING
			}
			if ((!Ext.isEmpty(record.get(mCarModel.carCount.name)) && Ext.isEmpty(record.get(mCarModel.discount.name)))) {
				return PSAFS.i18n.text.customer.contract.msg.CARMODULELLISTISINVALID;
			}
			if ((record.get(mCarModel.carCountRequired.name) &&
				Ext.isEmpty(record.get(mCarModel.carCount.name)) &&
				!Ext.isEmpty(record.get(mCarModel.discount.name)))) {
				return PSAFS.i18n.text.customer.contract.msg.DISCOUNTISSPECIFIEDBUTCARCOUNTISMISSING;
			}
		}

		if (contractDetail.advertisingSubsidy &&
			BC.utils.RecordUtils.idOf(contractDetail.advertisingSubsidyAssignmentType) === PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name) {

			if (advertisingSubsidyListStore.count() === 0) {
				return PSAFS.i18n.text.customer.contract.msg.NO_SPECIFIED_SUBSIDY_STEPS;
			}

			for (i = 0; i < advertisingSubsidyListStore.count(); i++) {
				record = advertisingSubsidyListStore.getAt(i);

				if (Ext.isEmpty(record.get(mSubsidy.applicationFrom.name)) ||
					Ext.isEmpty(record.get(mSubsidy.applicationTo.name)) ||
					Ext.isEmpty(record.get(mSubsidy.advertisingSubsidy.name))) {
					return PSAFS.i18n.text.customer.contract.msg.ADVERTISING_SUBSIDY_LIST_IS_INVALID;
				}
			}
		}
		return false;
	},

	/**
	 * Updates total count field
	 */
	onCarCountChanged: function () {
		var store = this.getStore('carModelBonusListStore'),
			totalCount = store.sum(PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata.carCount.name);
		this.getViewModel().set('contractBonus.' + PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel.metadata.totalCarCount.name, totalCount);
	},


	// CustomerContractBodyPeriodSplitDialog =============================================================

	/**
	 * @param {PSAFS.view.customer.contract.CustomerContractBodyPeriodSplitDialog} dialog
	 */
	onCustomerContractBodyPeriodSplitDialogBeforeShow: function (dialog) {
		var dateField = dialog.down('bcDateField'),
			displayField = dialog.down('bcDisplayField'),
			vm = this.getViewModel(),
			/** @type {PSAFS.customer.contract.CustomerContractBonusOTO} */
			contractBonus = vm.get('contractBonus'),
			/** @type {PSAFS.customer.contract.CustomerContractDetailOTO|null} */
			contractDetail = vm.get('contractDetail'),
			text;

		var compareDates = function (date1, date2) {
			var d1 = Ext.isDate(date1) ? date1 : Ext.Date.parse(date1, BC.utils.ComponentConstants.dateFormat.dateTime);
			var d2 = Ext.isDate(date2) ? date2 : Ext.Date.parse(date2, BC.utils.ComponentConstants.dateFormat.dateTime);
			if (Ext.isDate(d1) && Ext.isDate(d2)) {
				if (d1 > d2) {
					return 1;
				} else if (d1 < d2) {
					return -1;
				} else {
					return 0;
				}
			}
			return false;
		};

		dateField.setValue(contractBonus.recommendedNewContractPeriodDate);
		dateField.setMinValue(contractBonus.minimalNewContractPeriodDate);


		if (contractBonus.maximalNewContractPeriodDate != null && contractDetail.validUntil != null) {
			(compareDates(contractBonus.maximalNewContractPeriodDate, contractDetail.validUntil))
				? dateField.setMaxValue(contractDetail.validUntil)
				: dateField.setMaxValue(contractBonus.maximalNewContractPeriodDate);
		}

		if (contractBonus.lastCarBonusApplicationSalesContractDate) {
			text = BC.utils.DateUtils.formatDate(contractBonus.lastCarBonusApplicationSalesContractDate, BC.utils.ComponentConstants.dateFormat.dateOnly);
			text = Ext.String.format('(' + PSAFS.i18n.text.customer.contract.text.LAST_CAR_APPLICATION + ')', text);
			displayField.setValue(text);
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 */
	onPeriodSplit: function (component) {
		/** @type {PSAFS.view.customer.contract.CustomerContractBodyPeriodSplitDialog} */
		var dialog = this.getView().getPeriodSplitDialog();

		dialog.show();
		//resolveEditableContractPeriod(customerContractPeriodActionEnum.SPLIT.name);
	},


	/**
	 * @param {PSAFS.view.customer.contract.CustomerContractBodyPeriodSplitDialog} dialog
	 * @param {Date} splitDate
	 */
	onCustomerContractBodyPeriodSplitDialogSave: function (dialog, splitDate) {
		var periodId = this.getViewModel().get('contractPeriod').id;

		this.getPeriodCache().splitPeriod(
			periodId,
			this.createCustomerContractAdvertisingSubsidyDataITO(),
			this.createCustomerContractBonusITO(periodId, splitDate),
			splitDate);
	},

	onAssignCarModelBtnClick: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getAssignCarModelDialog();

		dlg.show();
	},

	onAssignCarModel: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getAssignCarModelDialog(),
			carModelStore = vm.getStore('carModelStore'),
			carModelId = vm.get('selectedCarModel').getId(),
			params = this.createCustomerContractAdvertisingSubsidyDataITO();

		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO} */
		var contractDetail = vm.get('contractDetail');

		v.setLoading(true);
		params.customerContractId = contractDetail.customerContractId;
		params.customerContractPeriodId = this.getPeriodId(vm.get('customerContractPeriodId'));
		params.customerContractConditionId = vm.get('contractBonus.customerContractConditionId');
		params.carModelId = carModelId;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/createAssignedCarModelRecord.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.customer.contract.CustomerContractCarModelBonusOTO} data
				 */
				var data = result.data;
				var item;

				if (result.success && data) {
					if (Ext.isObject(data.advertisingSubsidyMap)) {
						//WKZ-steps: values to columns distribution
						for (item in data.advertisingSubsidyMap) {
							data[item] = data.advertisingSubsidyMap[item];
						}
					}
					vm.getStore('carModelBonusListStore').add(data);
					dlg.hide();

					if (carModelStore) {
						carModelStore.reload();
					}
				}
				v.setLoading(false);
			})
			.done();
	},

	onCarModelAssignDialogClose: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getAssignCarModelDialog();

		dlg.hide();
	},

	carModelBonusStoreDataChange: function (store) {
		var me = this,
			vm = me.getViewModel(),
			carModelBonusList = store.getRange(),
			excludedCustomerContractCarModelConditionIdList = [];

		for (var i = 0; i < carModelBonusList.length; i++) {
			excludedCustomerContractCarModelConditionIdList.push(carModelBonusList[i].getId());
		}
		vm.set('excludedCustomerContractCarModelConditionIdList', excludedCustomerContractCarModelConditionIdList);
	},

	onCarModelRemovalBtnClick: function () {
		var me = this,
			vm = me.getViewModel(),
			selectedCarModel = vm.get('selectedCarModel'),
			carModelStore = vm.getStore('carModelStore');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE,
			PSAFS.i18n.text.customer.contract.DELETESELECTEDMODEL,
			function (choice) {
				if (choice === 'yes') {
					if (selectedCarModel) {
						vm.getStore('carModelBonusListStore').remove(selectedCarModel);
						vm.set('selectedCarModel', null);

						if (carModelStore) {
							carModelStore.reload();
						}
					}
				}
			}
		);
	},

	/**
	 * Returns periodId and converts temporary ids ['NEW', 'SPLIT'] to null
	 * @param {Ext.data.Model|Object|String|null}period
	 * @return {String|null}
	 */
	getPeriodId: function (period) {
		var id = BC.utils.RecordUtils.idOf(period);
		if (id === 'NEW' || id === 'SPLIT') {
			id = null;
		}
		return id;
	},

	onOnlyOpenCarModelCheckBoxChange: function (c, newVal) {
		var me = this,
			vm = me.getViewModel();

		vm.set('onlyOpenCarModels', newVal);
		vm.notify();
		me.reloadCarModelStore();
	},

	onOnlySignificantCarModelCheckBoxChange: function (c, newVal) {
		var me = this,
			vm = me.getViewModel();

		vm.set('onlySignificantCarModels', newVal);
		vm.notify();
		me.reloadCarModelStore();
	},

	reloadCarModelStore: function () {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('carModelStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {String} mode - item of {@link BC.utils.BehaviorUtils.modes}
	 * @param {String} customerContractConditionCarModelId
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 */
	openCustomCarModelDialog: function (mode, customerContractConditionCarModelId, carModelOTO) {
		var me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			dlg = v.add(v.getCustomCarModelDialog()),
			mode = Ext.isObject(mode) ? BC.utils.BehaviorUtils.modes.create : mode;
		dlg.initDialog(
			mode,
			customerContractConditionCarModelId,
			carModelOTO,
			vm.get('customerContractId'),
			this.getPeriodId(vm.get('customerContractPeriodId')),
			vm.get('contractDetail.contractBonus.customerContractConditionId'));
	}
});
