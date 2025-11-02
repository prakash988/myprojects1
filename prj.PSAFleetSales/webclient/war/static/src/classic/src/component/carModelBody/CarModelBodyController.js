/**
 * CarModel Body Controller
 *
 * @author User
 * @since 05-09-2019
 */
Ext.define('PSAFS.component.carModelBody.CarModelBodyController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCarModelBodyController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.utils.MandantUtils'
	],

	createCarModelOTO: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('tabMode'),
			/**
			 * @type {PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 *
			 * @type {PSAFS.admin.CarModelDetailOTO} params
			 */
			params = {},
			carBodyAttrType = vm.get('selectedCarBodyAttrType'),
			carBodyAttrStore = vm.getStore('selectedCarBodiesStore'),
			carBodyAttr = [],

			carDesignAttrType = vm.get('selectedCarDesignAttrType'),
			carDesignAttrStore = vm.getStore('selectedCarDesignsStore'),
			carDesignAttr = [],

			carEngineAttrType = vm.get('selectedCarEngineAttrType'),
			carEngineAttrStore = vm.getStore('selectedCarEngineStore'),
			carEngineAttr = [],

			carGearBoxAttrType = vm.get('selectedCarGearBoxAttrType'),
			carGearBoxAttrStore = vm.getStore('selectedCarGearBoxStore'),
			carGearBoxAttr = [],

			carCountryAttrType = vm.get('selectedCarCountryAttrType'),
			carCountryAttrStore = vm.getStore('selectedCarCountryStore'),
			carCountryAttr = [],

			carCustomerSegmentAttrType = vm.get('selectedCarCustomerSegmentAttrType'),
			carCustomerSegmentAttrStore = vm.getStore('selectedCarCustomerSegmentStore'),
			carCustomerSegmentAttr = [],

			carModelYearAttrType = vm.get('selectedCarModelYearAttrType'),
			carModelYearAttrStore = vm.getStore('selectedCarModelYearStore'),
			carModelYearAttr = [],

			carFuelYearAttrType = vm.get('selectedCarFuelAttrType'),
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
			carBodyAttr.push(record.data);
		});

		carDesignAttrStore.each(function (record) {
			carDesignAttr.push(record.data);
		});

		carEngineAttrStore.each(function (record) {
			carEngineAttr.push(record.data);
		});

		carGearBoxAttrStore.each(function (record) {
			carGearBoxAttr.push(record.data);
		});

		carCountryAttrStore.each(function (record) {
			carCountryAttr.push(record.data);
		});

		carCustomerSegmentAttrStore.each(function (record) {
			carCustomerSegmentAttr.push(record.data);
		});

		carModelYearAttrStore.each(function (record) {
			carModelYearAttr.push((record.data));
		});

		carFuelAttrStore.each(function (record) {
			carFuelAttr.push(record);
		});

		carBodyAttrITO.carModelAttributeAssignmentType = carBodyAttrType;
		carBodyAttrITO.carModelAttributeType = vm.get('carModelDetailData').carBody.carModelAttributeType;
		carBodyAttrITO.valueList = carBodyAttr;

		carDesignAttrITO.carModelAttributeAssignmentType = carDesignAttrType;
		carDesignAttrITO.carModelAttributeType = vm.get('carModelDetailData').carDesign.carModelAttributeType;
		carDesignAttrITO.valueList = carDesignAttr;

		carEngineAttrITO.carModelAttributeAssignmentType = carEngineAttrType;
		carEngineAttrITO.carModelAttributeType = vm.get('carModelDetailData').carEngine.carModelAttributeType;
		carEngineAttrITO.valueList = carEngineAttr;

		carGearBoxAttrITO.carModelAttributeAssignmentType = carGearBoxAttrType;
		carGearBoxAttrITO.carModelAttributeType = vm.get('carModelDetailData').carGearBox.carModelAttributeType;
		carGearBoxAttrITO.valueList = carGearBoxAttr;

		carCountryAttrITO.carModelAttributeAssignmentType = carCountryAttrType;
		carCountryAttrITO.carModelAttributeType = vm.get('carModelDetailData').carCountry.carModelAttributeType;
		carCountryAttrITO.valueList = carCountryAttr;

		carCustomerSegmentAttrITO.carModelAttributeAssignmentType = carCustomerSegmentAttrType;
		carCustomerSegmentAttrITO.carModelAttributeType = vm.get('carModelDetailData').carCustomerSegment.carModelAttributeType;
		carCustomerSegmentAttrITO.valueList = carCustomerSegmentAttr;

		carModelYearAttrITO.carModelAttributeAssignmentType = carModelYearAttrType;
		carModelYearAttrITO.carModelAttributeType = vm.get('carModelDetailData').carModelYear.carModelAttributeType;
		carModelYearAttrITO.valueList = carModelYearAttr;

		carFuelAttrITO.carModelAttributeAssignmentType = carFuelYearAttrType;
		carFuelAttrITO.carModelAttributeType = vm.get('carModelDetailData').carFuel.carModelAttributeType;
		carFuelAttrITO.valueList = carFuelAttr;

		params.affectedLcdvCodesReportGenerationPermissionLevel = vm.get('affectedLcdvCodesReportGenerationPermissionLevel');
		params.carDesign = carDesignAttrITO;
		params.carModelYear = carModelYearAttrITO;
		params.carFuel = carFuelAttrITO;
		params.carCustomerSegment = carCustomerSegmentAttrITO;
		params.carCountry = carCountryAttrITO;
		params.carGearBox = carGearBoxAttrITO;
		params.carEngine = carEngineAttrITO;
		params.carLine = vm.get('selectedCarLine').data;
		params.carModelCode = v.down('form').getForm().findField("carModelCode").getValue();
		params.carModelType = vm.get('carModelType');

		var utilizationType = vm.get('selectedCarUtilizationAttrType');
		params.carUtilization = (utilizationType && Ext.isObject(utilizationType) && utilizationType.isModel) ? utilizationType.data : utilizationType;

		params.carModelName = carModelDetailData.carModelName;
		params.year = carModelDetailData.year;
		params.description = v.down('form').getForm().findField('description').getValue();
		params.active = carModelDetailData.active;
		params.carBody = carBodyAttrITO;
		params.carLineId = vm.get('carLineId');
		params.used = v.down('form').getForm().findField('used').getValue();
		params.significant = v.down('form').getForm().findField('significant').getValue();
		params.significantFieldViewingPermissionLevel = carModelDetailData.significantFieldViewingPermissionLevel;
		params.state = v.down('form').getForm().findField('state').getValue();
		params.stateFieldViewingPermissionLevel = carModelDetailData.stateFieldViewingPermissionLevel;
		params.changeTimestamp = carModelDetailData.changeTimestamp;
		params.changedAt = carModelDetailData.changedAt;
		params.changedByUserName = carModelDetailData.changedByUserName;
		params.createdAt = carModelDetailData.createdAt;
		params.createdByUserName = carModelDetailData.createdByUserName;
		params.carModelId = vm.get('carModelId');

		return params;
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

		var utilizationType = vm.get('selectedCarUtilizationAttrType');
		params.carUtilization = BC.utils.RecordUtils.idOf(utilizationType);
		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			params.changeTimestamp = carModelDetailData.changeTimestamp;
			params.carModelId = vm.get('carModelId');
		}

		return params;
	},

	isFormValid: function () {
		return this.getView().down('form').isValid();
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
			v.setLoading(true);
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
				).always(v.setLoading.bind(v, false))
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
		} else {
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
		} else {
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
		} else {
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
		} else {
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
		} else {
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
		} else {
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
		} else {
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
		} else {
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
			}, v.up().getCarModelDetailTabConfig())
		);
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
	}

});