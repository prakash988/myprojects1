/**
 * CarModelDetailTabController
 *
 * @author Sreeraj Rajappan
 * @since 01-08-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCarModelDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.admin.CarModelDetailOTOModel',
		'PSAFS.utils.MandantUtils'
	],

	uses: [
		'PSAFS.i18n'
	],

	onRender: function () {
		var me = this,
			vm = me.getViewModel();

		// Make sure all the required formulae are evaluated first
		vm.notify();
		me.onRefresh();
	},

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			mode = vm.get('tabMode'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'admin/readCarModelDetailForNew.json' : 'admin/readCarModelDetail.json',
			params = {
				carModelId: vm.get('carModelId'),
				mandantContext: vm.get('mandantContext')
			};

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.admin.CarModelDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						var metaData = PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata,
							/**
							 * @type{PSAFS.admin.CarModelAttributeOTO} data
							 */
							carDesignAttribute = data.carDesign,
							carEngineAttribute = data.carEngine,
							carGearBoxAttribute = data.carGearBox,
							carCountryAttribute = data.carCountry,
							carCustomerSegmentAttribute = data.carCustomerSegment,
							carModelYearAttribute = data.carModelYear,
							carFuelAttribute = data.carFuel;

						vm.set('carModelDetailData', data);
						var selectedCarModelYearAttrArray = carModelYearAttribute.valueList,
							selectedCarModelYearAttr = [];

						for (var i = 0; i < selectedCarModelYearAttrArray.length; i++) {
							selectedCarModelYearAttr.push({ text: selectedCarModelYearAttrArray[i] });
						}

						vm.getStore('selectedCarBodiesStore').loadRawData(data.carBody.valueList);
						vm.getStore('selectedCarDesignsStore').loadRawData(carDesignAttribute.valueList);
						vm.getStore('selectedCarEngineStore').loadRawData(carEngineAttribute.valueList);
						vm.getStore('selectedCarGearBoxStore').loadRawData(carGearBoxAttribute.valueList);
						vm.getStore('selectedCarCountryStore').loadRawData(carCountryAttribute.valueList);
						vm.getStore('selectedCarCustomerSegmentStore').loadRawData(carCustomerSegmentAttribute.valueList);
						vm.getStore('selectedCarModelYearStore').loadRawData(selectedCarModelYearAttr);
						vm.getStore('selectedCarFuelStore').loadRawData(carFuelAttribute.valueList);

						vm.set('selectedCarBodyAttrType', data.carBody.carModelAttributeAssignmentType);
						vm.set('selectedCarDesignAttrType', data.carDesign.carModelAttributeAssignmentType);
						vm.set('selectedCarEngineAttrType', data.carEngine.carModelAttributeAssignmentType);
						vm.set('selectedCarGearBoxAttrType', data.carGearBox.carModelAttributeAssignmentType);
						vm.set('selectedCarCountryAttrType', data.carCountry.carModelAttributeAssignmentType);
						vm.set('selectedCarCustomerSegmentAttrType', data.carCustomerSegment.carModelAttributeAssignmentType);
						vm.set('selectedCarModelYearAttrType', data.carModelYear.carModelAttributeAssignmentType);
						vm.set('selectedCarFuelAttrType', data.carFuel.carModelAttributeAssignmentType);

						if (data.carUtilization) {
							vm.set('carUtilizationDisabled', false);
							v.lookupReference('carUtilizationAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}
						else {
							vm.set('carUtilizationDisabled', true);
							v.lookupReference('carUtilizationAttrContainer').addCls('highlight-background-neutral');
						}

						if (data.carBody.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
							vm.set('carBodyDisabled', true);
							v.lookupReference('carBodyAttrContainer').addCls('highlight-background-neutral');
						}
						else {
							v.lookupReference('carBodyAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}

						if (data.carDesign.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
							vm.set('carDesignDisabled', true);
							v.lookupReference('carDesignAttrContainer').addCls('highlight-background-neutral');
						}
						else {
							v.lookupReference('carDesignAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}

						if (data.carEngine.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
							vm.set('carEngineDisabled', true);
							v.lookupReference('carEngineAttrContainer').addCls('highlight-background-neutral');
						}
						else {
							v.lookupReference('carEngineAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}

						if (data.carGearBox.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
							vm.set('carGearBoxDisabled', true);
							v.lookupReference('carGearBoxAttrContainer').addCls('highlight-background-neutral');
						}
						else {
							v.lookupReference('carGearBoxAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}

						if (data.carCountry.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
							vm.set('carCountryDisabled', true);
							v.lookupReference('carCountryAttrContainer').addCls('highlight-background-neutral');
						}
						else {
							v.lookupReference('carCountryAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}

						if (data.carCustomerSegment.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
							vm.set('carCustomerSegmentDisabled', true);
							v.lookupReference('carCustomerSegmentAttrContainer').addCls('highlight-background-neutral');
						}
						else {
							v.lookupReference('carCustomerSegmentAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}

						if (data.carModelYear.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
							vm.set('carModelYearDisabled', true);
							v.lookupReference('carModelYearAttrContainer').addCls('highlight-background-neutral');
						}
						else {
							v.lookupReference('carModelYearAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}

						if (data.carFuel.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
							vm.set('carFuelDisabled', true);
							v.lookupReference('carFuelAttrContainer').addCls('highlight-background-neutral');
						}
						else {
							v.lookupReference('carFuelAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}

						vm.set('tabMode', mode);

						vm.set(metaData.carModelDeletionPermissionLevel.name, data.carModelDeletionPermissionLevel);
						vm.set(metaData.carModelModificationPermissionLevel.name, data.carModelModificationPermissionLevel);
						vm.set(metaData.affectedLcdvCodesReportGenerationPermissionLevel.name, data.affectedLcdvCodesReportGenerationPermissionLevel);
						vm.set(metaData.carModelCopyingPermissionLevel.name, data.carModelCopyingPermissionLevel);


						if(data.stateFieldViewingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name){
							vm.set('stateFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
						}
						else{
							vm.set('stateFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
						}

						if(data.significantFieldViewingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name){
							vm.set('significantFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
						}
						else{
							vm.set('significantFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
						}

						vm.notify();
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onDelete: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {};

		params.carModelId = vm.get('carModelId');
		params.mandantContext = vm.get('mandantContext');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				v.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'admin/deleteCarModel.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext'),
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {

							BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

								if (v.hasListener('datachanged')) {
									v.fireEvent('datachanged');
								}

								v.destroy();
							});
						}
					})
					.done();
			}
			else {
				v.setLoading(false);
			}
		});
	},

	onEdit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
		v.lookupReference('psafsDeleteBtn').setHidden(true); //temporary bug fix
		v.lookupReference('psafsEditBtn').setHidden(true); //temporary bug fix
		vm.notify();
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('tabMode'),
			form = v.down('bcFormPanel'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'admin/createCarModel.json' : 'admin/modifyCarModel.json',
			params = me.createCarModelITO();

		if (!me.isFormValid(form)) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		params.mandantContext = vm.get('mandantContext');
		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			params.updateUsedCarModel = vm.get('updateUsedCarModel');
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					if (result.success) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}

							if (mode === BC.utils.BehaviorUtils.modes.create) {
								var data = result.data;
								vm.set('carModelId', data.id);
								vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
								me.onRender();
							}
							else {
								/**
								 * @type {PSAFS.admin.CarModelModificationResultOTO}
								 */
								var modificationResult = result.data;

								if (!modificationResult.success && modificationResult.carModelUsedInContracts) {
									Ext.MessageBox.show({
										msg: Ext.String.format(PSAFS.i18n.text.admin.model.detail.messagebox.msg.MODIFICATION_RESULT_MESSAGE, modificationResult.customerContractCount, modificationResult.carBonusApplicationCount),
										buttons: Ext.MessageBox.OKCANCEL,
										icon: Ext.MessageBox.WARNING,
										fn: function (btn) {
											if (btn === 'ok') {

												vm.set('updateUsedCarModel', true);
												me.onSave();
											}
											else {
												vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
											}
										}
									});
								} else {
									vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
									me.onRender();
								}
							}
						});
					}
					v.setLoading(false);
				}
			)
			.done();
	},

	createCarModelITO: function () {
		var me = this,
			vm = me.getViewModel(),
			mode = vm.get('tabMode'),
			/**
			 * @type {PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 *
			 * @type {PSAFS.admin.ChangedCarModelITO / PSAFS.admin.NewCarModelITO} params
			 */
			params = {},

			selectedCarBodyAttrType = vm.get('selectedCarBodyAttrType'),
			carBodyAttrType = Ext.isObject(selectedCarBodyAttrType) ? selectedCarBodyAttrType.id : selectedCarBodyAttrType,
			carBodyAttrStore = vm.getStore('selectedCarBodiesStore'),
			carBodyAttr = [],

			selectedCarDesignAttrType = vm.get('selectedCarDesignAttrType'),
			carDesignAttrType = Ext.isObject(selectedCarDesignAttrType) ? selectedCarDesignAttrType.id : selectedCarDesignAttrType,
			carDesignAttrStore = vm.getStore('selectedCarDesignsStore'),
			carDesignAttr = [],

			selectedCarEngineAttrType = vm.get('selectedCarEngineAttrType'),
			carEngineAttrType = Ext.isObject(selectedCarEngineAttrType) ? selectedCarEngineAttrType.id : selectedCarEngineAttrType,
			carEngineAttrStore = vm.getStore('selectedCarEngineStore'),
			carEngineAttr = [],

			selectedCarGearBoxAttrType = vm.get('selectedCarGearBoxAttrType'),
			carGearBoxAttrType = Ext.isObject(selectedCarGearBoxAttrType) ? selectedCarGearBoxAttrType.id : selectedCarGearBoxAttrType,
			carGearBoxAttrStore = vm.getStore('selectedCarGearBoxStore'),
			carGearBoxAttr = [],

			selectedCarCountryAttrType = vm.get('selectedCarCountryAttrType'),
			carCountryAttrType = Ext.isObject(selectedCarCountryAttrType) ? selectedCarCountryAttrType.id : selectedCarCountryAttrType,
			carCountryAttrStore = vm.getStore('selectedCarCountryStore'),
			carCountryAttr = [],

			selectedCarCustomerSegmentAttrType = vm.get('selectedCarCustomerSegmentAttrType'),
			carCustomerSegmentAttrType = Ext.isObject(selectedCarCustomerSegmentAttrType) ? selectedCarCustomerSegmentAttrType.id : selectedCarCustomerSegmentAttrType,
			carCustomerSegmentAttrStore = vm.getStore('selectedCarCustomerSegmentStore'),
			carCustomerSegmentAttr = [],

			selectedCarModelYearAttrType = vm.get('selectedCarModelYearAttrType'),
			carModelYearAttrType = Ext.isObject(selectedCarModelYearAttrType) ? selectedCarModelYearAttrType.id : selectedCarModelYearAttrType,
			carModelYearAttrStore = vm.getStore('selectedCarModelYearStore'),
			carModelYearAttr = [],

			selectedCarFuelAttrType = vm.get('selectedCarFuelAttrType'),
			carFuelYearAttrType = Ext.isObject(selectedCarFuelAttrType) ? selectedCarFuelAttrType.id : selectedCarFuelAttrType,
			carFuelAttrStore = vm.getStore('selectedCarFuelStore'),
			carFuelAttr = [],
			/**
			 * @type {PSAFS.admin.CarModelAttributeITO} carDesignAttrITO
			 */
			carBodyAttrITO = {},
			carDesignAttrITO = {},
			carEngineAttrITO = {},
			carGearBoxAttrITO = {},
			carCountryAttrITO = {},
			carCustomerSegmentAttrITO = {},
			carModelYearAttrITO = {},
			carFuelAttrITO = {};


		carBodyAttrStore.each(function (record) {
			carBodyAttr.push(record.id);
		});

		carDesignAttrStore.each(function (record) {
			carDesignAttr.push(record.id);
		});

		carEngineAttrStore.each(function (record) {
			carEngineAttr.push(record.id);
		});

		carGearBoxAttrStore.each(function (record) {
			carGearBoxAttr.push(record.id);
		});

		carCountryAttrStore.each(function (record) {
			carCountryAttr.push(record.id);
		});

		carCustomerSegmentAttrStore.each(function (record) {
			carCustomerSegmentAttr.push(record.id);
		});

		carModelYearAttrStore.each(function (record) {
			carModelYearAttr.push((record.data.text));
		});

		carFuelAttrStore.each(function (record) {
			carFuelAttr.push(record.id);
		});

		carBodyAttrITO.carModelAttributeAssignmentType = carBodyAttrType;
		carBodyAttrITO.valueList = carBodyAttr;

		carDesignAttrITO.carModelAttributeAssignmentType = carDesignAttrType;
		carDesignAttrITO.valueList = carDesignAttr;

		carEngineAttrITO.carModelAttributeAssignmentType = carEngineAttrType;
		carEngineAttrITO.valueList = carEngineAttr;

		carGearBoxAttrITO.carModelAttributeAssignmentType = carGearBoxAttrType;
		carGearBoxAttrITO.valueList = carGearBoxAttr;

		carCountryAttrITO.carModelAttributeAssignmentType = carCountryAttrType;
		carCountryAttrITO.valueList = carCountryAttr;

		carCustomerSegmentAttrITO.carModelAttributeAssignmentType = carCustomerSegmentAttrType;
		carCustomerSegmentAttrITO.valueList = carCustomerSegmentAttr;

		carModelYearAttrITO.carModelAttributeAssignmentType = carModelYearAttrType;
		carModelYearAttrITO.valueList = carModelYearAttr;

		carFuelAttrITO.carModelAttributeAssignmentType = carFuelYearAttrType;
		carFuelAttrITO.valueList = carFuelAttr;


		params.carDesign = carDesignAttrITO;
		params.carModelYear = carModelYearAttrITO;
		params.carFuel = carFuelAttrITO;
		params.carCustomerSegment = carCustomerSegmentAttrITO;
		params.carCountry = carCountryAttrITO;
		params.carGearBox = carGearBoxAttrITO;
		params.carEngine = carEngineAttrITO;
		params.carModelName = carModelDetailData.carModelName;
		params.year = carModelDetailData.year;
		params.description = carModelDetailData.description;
		params.active = carModelDetailData.active;
		params.carBody = carBodyAttrITO;
		params.carLineId = vm.get('carLineId');
		params.carUtilization = Ext.isObject(carModelDetailData.carUtilization) ? carModelDetailData.carUtilization.id : carModelDetailData.carUtilization;
		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			params.changeTimestamp = carModelDetailData.changeTimestamp;
			params.carModelId = vm.get('carModelId');
		}

		return params;
	},

	isFormValid: function (form) {
		var isValid = true,
			fields = form.getForm().getFields();

		fields.each(function (field) {
			if (!field.isHidden || (field.isHidden && !field.isHidden())) {
				isValid = isValid && field.isValid();
			}
		});

		return isValid;
	},

	onCancel: function () {
		var me = this,
			v = me.getView(),
			vm = this.getViewModel();

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (btn) {
			if (btn === 'yes') {
				if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.edit) {
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
				else {
					v.destroy();
				}
			}
		});
	},

	onYearSelect: function (c, record) {
		var me = this,
			vm = me.getViewModel(),
			val = record.getData(),
			year = Ext.isObject(val) ? val.text : val,
			store = vm.getStore('carModelStore');

		vm.set('carModelDetailData.year', year);
		if (store) {
			store.reload();
		}
	},

	onShowSearchCarBody: function (multiSelector) {
		var vm = this.getViewModel(),
			/** @type{PSAFS.admin.CarModelDetailOTO} */
			carModelDetailData = vm.get('carModelDetailData'),
			store = vm.getStore('availableCarBodiesStore');

		this.showSearchValues(multiSelector, store, carModelDetailData.carBody);
	},

	onShowSearchCarDesign: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 * @type{PSAFS.admin.CarModelAttributeOTO} data
			 */
			carDesignAttribute = carModelDetailData.carDesign,
			store = vm.getStore('availableCarDesignsStore');

		me.showSearchValues(multiSelector, store, carDesignAttribute);
	},

	onShowSearchCarEngine: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 * @type{PSAFS.admin.CarModelAttributeOTO} data
			 */
			carDesignAttribute = carModelDetailData.carEngine,
			store = vm.getStore('availableCarEngineStore');

		me.showSearchValues(multiSelector, store, carDesignAttribute);
	},

	onShowSearchCarGearBox: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 * @type{PSAFS.admin.CarModelAttributeOTO} data
			 */
			carDesignAttribute = carModelDetailData.carGearBox,
			store = vm.getStore('availableCarGearBoxStore');

		me.showSearchValues(multiSelector, store, carDesignAttribute);
	},

	onShowSearchCarCountry: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 * @type{PSAFS.admin.CarModelAttributeOTO} data
			 */
			carDesignAttribute = carModelDetailData.carCountry,
			store = vm.getStore('availableCarCountryStore');

		me.showSearchValues(multiSelector, store, carDesignAttribute);
	},

	onShowSearchCarCustomerSegment: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 * @type{PSAFS.admin.CarModelAttributeOTO} data
			 */
			carDesignAttribute = carModelDetailData.carCustomerSegment,
			store = vm.getStore('availableCarCustomerSegmentStore');

		me.showSearchValues(multiSelector, store, carDesignAttribute);
	},

	onShowSearchCarModelYear: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('availableCarModelYearStore');

		multiSelector.onShowSearch.call(multiSelector);
		if (store && !store.isLoaded()) {
			store.load();
		}
	},

	onShowSearchCarFuel: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 * @type{PSAFS.admin.CarModelAttributeOTO} data
			 */
			carDesignAttribute = carModelDetailData.carFuel,
			store = vm.getStore('availableCarFuelStore');

		me.showSearchValues(multiSelector, store, carDesignAttribute);
	},

	showSearchValues: function (multiSelector, store, carModelAttribute) {
		var vm = this.getViewModel();

		multiSelector.onShowSearch.call(multiSelector);
		if (store && !store.isLoaded()) {
			store.load({
				params: {
					carModelAttributeType: Ext.isObject(carModelAttribute.carModelAttributeType) ? carModelAttribute.carModelAttributeType.id : carModelAttribute.carModelAttributeType,
					carLineId: vm.get('carLineId')
				}
			});
		}
	},

	onCarLineSelect: function (c, record) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carLineId = Ext.isObject(record) ? record.id : null,
			data = vm.get('carModelDetailData'),
			/**
			 * @type{PSAFS.admin.CarModelAttributeOTO} data
			 */
			carBodyAttribute = data.carBody,
			carDesignAttribute = data.carDesign,
			carEngineAttribute = data.carEngine,
			carGearBoxAttribute = data.carGearBox,
			carCountryAttribute = data.carCountry,
			carCustomerSegmentAttribute = data.carCustomerSegment,
			carFuelAttribute = data.carFuel;

		vm.getStore('selectedCarDesignsStore').removeAll();
		vm.getStore('selectedCarEngineStore').removeAll();
		vm.getStore('selectedCarGearBoxStore').removeAll();
		vm.getStore('selectedCarCountryStore').removeAll();
		vm.getStore('selectedCarCustomerSegmentStore').removeAll();
		vm.getStore('selectedCarModelYearStore').removeAll();
		vm.getStore('selectedCarFuelStore').removeAll();

		vm.set('carLineId', carLineId);
		if (carLineId) {
			BC.utils.RequestUtils
				.ajax({
					url: 'admin/readDefaultCarUtilization.json',
					params: {
						carLineId: carLineId
					},
					tContext: vm.get('tContext'),
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {
						if (result.success) {

							vm.set('selectedCarUtilizationAttrType', result.data);
							v.lookupReference('carUtilizationAttrContainer').removeCls('highlight-background-neutral');
							v.lookupReference('carUtilizationAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
						}
					}
				)
				.done();


			vm.getStore('availableCarBodiesStore').reload({
				params: {
					carModelAttributeType: carBodyAttribute.carModelAttributeType,
					carLineId: carLineId
				}
			});
			vm.getStore('availableCarDesignsStore').reload({
				params: {
					carModelAttributeType: carDesignAttribute.carModelAttributeType,
					carLineId: carLineId
				}
			});
			vm.getStore('availableCarEngineStore').reload({
				params: {
					carModelAttributeType: carEngineAttribute.carModelAttributeType,
					carLineId: carLineId
				}
			});
			vm.getStore('availableCarGearBoxStore').reload({
				params: {
					carModelAttributeType: carGearBoxAttribute.carModelAttributeType,
					carLineId: carLineId
				}
			});
			vm.getStore('availableCarCountryStore').reload({
				params: {
					carModelAttributeType: carCountryAttribute.carModelAttributeType,
					carLineId: carLineId
				}
			});
			vm.getStore('availableCarCustomerSegmentStore').reload(
				{
					params: {
						carModelAttributeType: carCustomerSegmentAttribute.carModelAttributeType,
						carLineId: carLineId
					}
				}
			);
			vm.getStore('availableCarModelYearStore').reload();
			vm.getStore('availableCarFuelStore').reload({
				params: {
					carModelAttributeType: carFuelAttribute.carModelAttributeType,
					carLineId: carLineId
				}
			});
		}
	},

	onCarBodyAttributeAssignmentTypeSelect: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carBodyAttrContainer = v.lookupReference('carBodyAttrContainer'),
			val = Ext.isObject(newVal) ? newVal.id : null;

		if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {

			vm.getStore('selectedCarBodiesStore').removeAll();
			vm.set('carBodyDisabled', true);
			carBodyAttrContainer.removeCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			carBodyAttrContainer.addCls('highlight-background-neutral');
		}
		else {
			vm.set('carBodyDisabled', false);
			carBodyAttrContainer.removeCls('highlight-background-neutral');
			carBodyAttrContainer.addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
		}
	},

	onCarDesignAttributeAssignmentTypeSelect: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carDesignAttrContainer = v.lookupReference('carDesignAttrContainer'),
			val = Ext.isObject(newVal) ? newVal.id : null;

		if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {

			vm.getStore('selectedCarDesignsStore').removeAll();
			vm.set('carDesignDisabled', true);
			carDesignAttrContainer.removeCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			carDesignAttrContainer.addCls('highlight-background-neutral');
		}
		else {
			vm.set('carDesignDisabled', false);
			carDesignAttrContainer.removeCls('highlight-background-neutral');
			carDesignAttrContainer.addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
		}
	},

	onCarEngineAttributeAssignmentTypeSelect: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carEngineAttrContainer = v.lookupReference('carEngineAttrContainer'),
			val = Ext.isObject(newVal) ? newVal.id : null;

		if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {

			vm.getStore('selectedCarEngineStore').removeAll();
			vm.set('carEngineDisabled', true);
			carEngineAttrContainer.removeCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			carEngineAttrContainer.addCls('highlight-background-neutral');
		}
		else {
			vm.set('carEngineDisabled', false);
			carEngineAttrContainer.removeCls('highlight-background-neutral');
			carEngineAttrContainer.addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
		}
	},

	onCarGearBoxAttributeAssignmentTypeSelect: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carGearBoxAttrContainer = v.lookupReference('carGearBoxAttrContainer'),
			val = Ext.isObject(newVal) ? newVal.id : null;

		if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {

			vm.getStore('selectedCarGearBoxStore').removeAll();
			vm.set('carGearBoxDisabled', true);
			carGearBoxAttrContainer.removeCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			carGearBoxAttrContainer.addCls('highlight-background-neutral');
		}
		else {
			vm.set('carGearBoxDisabled', false);
			carGearBoxAttrContainer.removeCls('highlight-background-neutral');
			carGearBoxAttrContainer.addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
		}
	},

	onCarCountryAttributeAssignmentTypeSelect: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carCountryAttrContainer = v.lookupReference('carCountryAttrContainer'),
			val = Ext.isObject(newVal) ? newVal.id : null;

		if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {

			vm.getStore('selectedCarCountryStore').removeAll();
			vm.set('carCountryDisabled', true);
			carCountryAttrContainer.removeCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			carCountryAttrContainer.addCls('highlight-background-neutral');
		}
		else {
			vm.set('carCountryDisabled', false);
			carCountryAttrContainer.removeCls('highlight-background-neutral');
			carCountryAttrContainer.addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
		}
	},

	onCarCustomerSegmentAttributeAssignmentTypeSelect: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carCustomerSegmentAttrContainer = v.lookupReference('carCustomerSegmentAttrContainer'),
			val = Ext.isObject(newVal) ? newVal.id : null;

		if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {

			vm.getStore('selectedCarCustomerSegmentStore').removeAll();
			vm.set('carCustomerSegmentDisabled', true);
			carCustomerSegmentAttrContainer.removeCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			carCustomerSegmentAttrContainer.addCls('highlight-background-neutral');
		}
		else {
			vm.set('carCustomerSegmentDisabled', false);
			carCustomerSegmentAttrContainer.removeCls('highlight-background-neutral');
			carCustomerSegmentAttrContainer.addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
		}
	},

	onCarModelYearAttributeAssignmentTypeSelect: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carModelYearAttrContainer = v.lookupReference('carModelYearAttrContainer'),
			val = Ext.isObject(newVal) ? newVal.id : null;

		if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {

			vm.getStore('selectedCarModelYearStore').removeAll();
			vm.set('carModelYearDisabled', true);
			carModelYearAttrContainer.removeCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			carModelYearAttrContainer.addCls('highlight-background-neutral');
		}
		else {
			vm.set('carModelYearDisabled', false);
			carModelYearAttrContainer.removeCls('highlight-background-neutral');
			carModelYearAttrContainer.addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
		}
	},

	onCarFuelAttributeAssignmentTypeSelect: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carFuelAttrContainer = v.lookupReference('carFuelAttrContainer'),
			val = Ext.isObject(newVal) ? newVal.id : null;

		if (val === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {

			vm.getStore('selectedCarFuelStore').removeAll();
			vm.set('carFuelDisabled', true);
			carFuelAttrContainer.removeCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			carFuelAttrContainer.addCls('highlight-background-neutral');
		}
		else {
			vm.set('carFuelDisabled', false);
			carFuelAttrContainer.removeCls('highlight-background-neutral');
			carFuelAttrContainer.addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
		}
	},

	onTestModelDefinition: function () {
		var vm = this.getViewModel(),
			carModelId = vm.get('carModelId');

		if (carModelId) {
			return BC.utils.ResourceUtils.generateAndDownloadDocument({
				refreshType: 'wait',
				context: { mandantContext: vm.get('mandantContext') },
				requestConfig: {
					url: 'admin/generateAffectedLcdvCodesReport.json',
					params: { carModelId: carModelId }
				}
			}, true);
		}
	},

	onAddYearField: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getAddYearDialog();

		dlg.show();
	},

	onDeleteYearField: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getAddYearDialog(),
			store = vm.getStore('selectedCarModelYearStore'),
			selectedYearAttr = vm.get('selectedYearAttr');

		if (Ext.isEmpty(selectedYearAttr)) {
			BC.utils.MessageUtils.showNoRecordSelectedWarning();
			return;
		}

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				store.remove(selectedYearAttr);
				dlg.hide();
			}
		});
	},

	onSaveNewYearField: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getAddYearDialog(),
			store = vm.getStore('selectedCarModelYearStore');

		store.add({ text: vm.get('newCarModelYear') });
		dlg.hide();
	},

	onCloseDialog: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getAddYearDialog();

		dlg.hide();
	},

	onCopyCarModel: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						carModelId: vm.get('carModelId'),
						tabMode: BC.utils.BehaviorUtils.modes.create,
						mandantContext: vm.get('mandantContext')
					}
				}
			}, v.getCarModelDetailTabConfig())
		);
	}
});