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
		'PSAFS.modelGen.admin.CarModelAttributeITOModel',
		'PSAFS.modelGen.admin.CarModelAttributeOTOModel',
	],

	uses: [
		'PSAFS.component.carModelVersionListDialog.CarModelVersionListDialog'
	],

	getByToMetadataNullSafe: function (data, metadata){
		if(data){
			return  BC.utils.RecordUtils.getByTOMetadata(data, metadata);
		}else{
			return null;
		}
	},

	/**
	 * @returns {PSAFS.admin.CarModelDetailOTO}
	 */
	createCarModelOTO: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.admin.CarModelDetailOTO} carModelDetailData
			 */
			carModelDetailData = vm.get('carModelDetailData'),
			/**
			 *
			 * @type {PSAFS.admin.CarModelDetailOTO} params
			 */
			params = {},

			carModelYearAttrType = vm.get('selectedCarModelYearAttrType'),
			carModelYearAttrStore = vm.getStore('selectedCarModelYearStore'),
			carModelYearAttr = [],
			/**
			 * @type {PSAFS.admin.CarModelYearAttributeOTO} carDesignAttrITO
			 */
			carModelYearAttributeOTO = {};

		carModelYearAttrStore.each(function (record) {
			carModelYearAttr.push((record.data));
		});

		carModelYearAttributeOTO.carModelAttributeAssignmentType = carModelYearAttrType;
		if(Ext.isEmpty(vm.get('carModelDetailData.carModelYear'))){
			carModelYearAttributeOTO.carModelAttributeType = null;
		}else{
			carModelYearAttributeOTO.carModelAttributeType = vm.get('carModelDetailData.carModelYear.carModelAttributeType');
		}
		carModelYearAttributeOTO.valueList = carModelYearAttr;

		params.carBody = this.getByToMetadataNullSafe(carModelDetailData.carBody, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.carDesign = this.getByToMetadataNullSafe(carModelDetailData.carDesign, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.carFuel = this.getByToMetadataNullSafe(carModelDetailData.carFuel, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.commercialCarModel = this.getByToMetadataNullSafe(carModelDetailData.commercialCarModel, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.commercialCarModelVersion = this.getByToMetadataNullSafe(carModelDetailData.commercialCarModelVersion, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.logisticCarModelVersion = this.getByToMetadataNullSafe(carModelDetailData.logisticCarModelVersion, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.carSerie = this.getByToMetadataNullSafe(carModelDetailData.carSerie, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.carSpecialSerie = this.getByToMetadataNullSafe(carModelDetailData.carSpecialSerie, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.carCustomerSegment = this.getByToMetadataNullSafe(carModelDetailData.carCustomerSegment, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.carCountry = this.getByToMetadataNullSafe(carModelDetailData.carCountry, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.carGearBox = this.getByToMetadataNullSafe(carModelDetailData.carGearBox, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);
		params.carEngine = this.getByToMetadataNullSafe(carModelDetailData.carEngine, PSAFS.modelGen.admin.CarModelAttributeOTOModel.metadata);

		params.carModelYear = carModelYearAttributeOTO;
		params.carLine = vm.get('selectedCarLine').data;
		params.carModelCode = v.down('form').getForm().findField("carModelCode").getValue();
		params.carModelType = vm.get('carModelType');

		var utilizationType = vm.get('selectedCarUtilizationAttrType');
		params.carUtilization = (utilizationType && Ext.isObject(utilizationType) && utilizationType.isModel) ? utilizationType.data : utilizationType;

		params.carModelName = carModelDetailData.carModelName;
		params.year = carModelDetailData.year;
		params.description = v.down('form').getForm().findField('description').getValue();
		params.active = carModelDetailData.active;
		params.used = v.down('form').getForm().findField('used').getValue();
		params.significant = v.down('form').getForm().findField('significant').getValue();
		params.state = v.down('form').getForm().findField('state').getValue();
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
			selectedCarModelYearAttrType = vm.get('selectedCarModelYearAttrType'),
			carModelYearAttrType = Ext.isObject(selectedCarModelYearAttrType) ? selectedCarModelYearAttrType.id : selectedCarModelYearAttrType,
			carModelYearAttrStore = vm.getStore('selectedCarModelYearStore'),
			carModelYearAttr = [],
			/**
			 * @type {PSAFS.admin.CarModelAttributeITO} carDesignAttrITO
			 */
			carModelYearAttrITO = {};

		carModelYearAttrStore.each(function (record) {
			carModelYearAttr.push((record.data.text));
		});

		if(carModelYearAttrType) {
			carModelYearAttrITO.carModelAttributeAssignmentType = carModelYearAttrType;
			carModelYearAttrITO.valueList = carModelYearAttr;
		}else{
			carModelYearAttrITO = null;
		}

		params.carBody = this.getByToMetadataNullSafe(carModelDetailData.carBody, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.carDesign = this.getByToMetadataNullSafe(carModelDetailData.carDesign, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.carFuel = this.getByToMetadataNullSafe(carModelDetailData.carFuel, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.carCustomerSegment = this.getByToMetadataNullSafe(carModelDetailData.carCustomerSegment, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.carCountry = this.getByToMetadataNullSafe(carModelDetailData.carCountry, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.carGearBox = this.getByToMetadataNullSafe(carModelDetailData.carGearBox, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.carEngine = this.getByToMetadataNullSafe(carModelDetailData.carEngine, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.commercialCarModel = this.getByToMetadataNullSafe(carModelDetailData.commercialCarModel, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.commercialCarModelVersion = this.getByToMetadataNullSafe(carModelDetailData.commercialCarModelVersion, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.logisticCarModelVersion = this.getByToMetadataNullSafe(carModelDetailData.logisticCarModelVersion, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.carSerie = this.getByToMetadataNullSafe(carModelDetailData.carSerie, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);
		params.carSpecialSerie = this.getByToMetadataNullSafe(carModelDetailData.carSpecialSerie, PSAFS.modelGen.admin.CarModelAttributeITOModel.metadata);

		params.carModelYear = carModelYearAttrITO;

		params.carModelName = carModelDetailData.carModelName;
		params.year = carModelDetailData.year;
		params.description = carModelDetailData.description;
		params.active = carModelDetailData.active;
		params.carLineId = vm.get('carLineId');
		params.marketId = vm.get('marketId');
		params.mandantId = vm.get('mandantId');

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

	onMarketSelect: function (combo) {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('mandantStore');
		if (combo) {
			vm.set('marketId', combo.value);
			if (combo.hasFocus === true) {
				vm.set('mandantSelection', null);
				if (store) {
					store.reload({
						params: {
							marketId: combo.value
						}
					})
				}

				me.clearMarketMandantDependentData(combo.value, null);
			}
		}
	},

	onMandantSelect: function (combo) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();
		if (combo) {
			vm.set('mandantId', combo.value);
			if (combo.hasFocus === true) {
				me.clearMarketMandantDependentData(vm.get('marketId'), combo.value);
				if(v.hasListener('refresh')){
					v.fireEvent('refresh');
				}
			}
		}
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

	onShowSearchCarModelYear: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('availableCarModelYearStore');

		multiSelector.onShowSearch.call(multiSelector);
		if (store && !store.isLoaded()) {
			store.load();
		}
	},

	clearMarketMandantDependentData(marketId, mandantId) {

		var me = this,
			vm = me.getViewModel();

		vm.set('selectedCarLine', null);
		vm.set('selectedCarUtilizationAttrType', null);

	},

	onCarLineSelect: function (c, record) {
		var v = this.getView(),
			vm = this.getViewModel(),
			carLineId = Ext.isObject(record) ? record.id : null,
			/**
			 * @type {PSAFS.admin.CarModelDetailOTO} data
			 */
			data = vm.get('carModelDetailData');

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
							v.lookupReference('carUtilizationAttrContainer').addCls('highlight-background-psa');
						}
					}
				).always(v.setLoading.bind(v, false))
				.done();

			vm.getStore('selectedCarModelYearStore').removeAll();
			vm.getStore('availableCarModelYearStore').reload();
			if(data.carModelYear){
				v.lookupReference('carModelYearAttrContainer').setHidden(false);
			}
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
			carModelYearAttrContainer.removeCls('highlight-background-psa');
			carModelYearAttrContainer.addCls('highlight-background-neutral');
		} else {
			vm.set('carModelYearDisabled', false);
			carModelYearAttrContainer.removeCls('highlight-background-neutral');
			carModelYearAttrContainer.addCls('highlight-background-psa');
		}
	},

	onTestModelDefinition: function () {
		var vm = this.getViewModel(),
			carModelId = vm.get('carModelId');

		if (carModelId) {
			return BC.utils.ResourceUtils.generateAndDownloadFile({
				refreshType: 'wait',
				context: { mandantContext: vm.get('mandantContext') },
				requestConfig: {
					url: 'admin/generateAffectedCarModelVersionCodesReport.json',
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
	},

	onLcdvVersionEdit: function (){
		const me = this,
			v = me.getView().up('psafsCarModelDetailTab2'),
			tabController = v.lookupController(),
			vm = me.getViewModel();
		let dlg = v.add({
			xtype: 'psafsCarModelVersionListDialog',
			viewModel: {
				data: {
					jsonControllerName: 'admin',
					carModelId: vm.get('carModelId')
				}
			}
		});
		dlg.on('datachanged',tabController.onRefresh, tabController);
		dlg.show();
	}

});