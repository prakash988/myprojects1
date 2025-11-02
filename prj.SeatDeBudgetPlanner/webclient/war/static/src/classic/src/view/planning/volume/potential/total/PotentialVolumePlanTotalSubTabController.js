/**
 * Potential Volume Plan Total SubTab Controller
 *
 * @author solan
 * @since 12-Oct-21
 */
Ext.define('SDBP.view.planning.volume.potential.total.PotentialVolumePlanTotalSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPotentialVolumePlanTotalSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'Ext.form.field.Checkbox',
		'Ext.util.Format',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel'
	],

	uses: [
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel'
	],

	onRender: function () {
		this.getView().setLoading(true);
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		this.readTotalData();
	},

	readTotalData: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			me = this,
			params = {
				potentialVolumePlanId: vm.get('potentialVolumePlanId'),
				potentialVolumePlanningSectionIdList: vm.get('isInit') ? null : vm.get('currentSelectedList'),
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'potentialVolume/readPlanTotalData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.potential.PotentialVolumePlanTotalDataOTO} */
				const data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('planTotalData', data);
						vm.set('carModelData', data.carModelData)

						const groupingFeature = v.down('sdbpPotentialVolumePlanGridPanel').getView().findFeature('grouping');
						if (groupingFeature) {
							if (data.carModelData.carBrandGroupingSupported) {
								groupingFeature.enable();
							} else {
								groupingFeature.disable();
							}
						}

						vm.getStore('carModelListStore').loadRawData(data.carModelData.carModelList)

						vm.set('currentSelectedList', data.selectedPotentialVolumePlanningSectionList);
						me.generateGroupCheckboxes(data.potentialVolumePlanningSectionList, data.selectedPotentialVolumePlanningSectionList)
						vm.set('isInit', false);
						vm.notify();
					});
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @param {Object[]} list {@link KeyValueOTO[]}
	 * @param {BCcDataId[]} selectedList
	 */
	generateGroupCheckboxes: function (list, selectedList) {
		let me = this,
			planningSectionListCheckBoxGroup = me.lookupReference('planningSectionListCheckBoxGroup');
		const cmpList = []
		planningSectionListCheckBoxGroup.removeAll();
		list.forEach((item) => {
			cmpList.push({
				xtype: 'checkbox',
				padding: '0 10 0 0',
				boxLabel: item.text,
				inputValue: item.id,
				checked: selectedList.findIndex((selectedItem) => selectedItem === item.id) >= 0,
			});
		});
		if (planningSectionListCheckBoxGroup) {
			planningSectionListCheckBoxGroup.add(cmpList);
		}
	},

	onCreateSection: function () {
		this.getView().fireEvent('createSectionTab');
	},

	onCalculate: function () {
		this.getView().fireEvent('calculateSubTab');
	},

	/**
	 * Car browse tab link renderer.
	 * @param {String} carFilterType
	 * @param {String} value
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemOTO} record
	 * @returns {String}
	 */
	linkRenderer: function (carFilterType, value, record) {
		const vm = this.getViewModel(),
			potentialVolumePlanId = vm.get('potentialVolumePlanId'),
			/** @type {SDBP.planning.volume.potential.PotentialVolumePlanCarModelDataOTO} */
			recordViewCarListPermissionLevel = record.get(SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel.metadata.viewCarListPermissionLevel.name);

		return recordViewCarListPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name
			?  BC.utils.LinkUtils.generateLink(value, function () {
				SDBP.MainTabPanel.openCarBrowseTab(carFilterType, potentialVolumePlanId, null, carBrand, null);
			})
			: value;
	},

	/**
	 * Car browse tab sumLink renderer.
	 * @param {String} carFilterType
	 * @param {String} value
	 * @param {Object} metaData
	 * @returns {String}
	 */
	sumLinkRenderer: function (carFilterType, value, metaData) {
		const vm = this.getViewModel(),
			carBrand = metaData.record.groupKey,
			potentialVolumePlanId = vm.get('potentialVolumePlanId'),
			/** @type {SDBP.planning.volume.potential.PotentialVolumePlanCarModelDataOTO} */
			recordViewCarListPermissionLevel = vm.get('carModelData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel.metadata.viewCarListPermissionLevel.name);

		return recordViewCarListPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name
			? BC.utils.LinkUtils.generateLink(value, function () {
				SDBP.MainTabPanel.openCarBrowseTab(carFilterType, potentialVolumePlanId, null, carBrand, null);
			})
			: value;
	},

	/**
	 *
	 * @param {String} value - potential volume value
	 * @param {Object} metaData
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemOTO} record
	 * @returns {String}
	 */
	potentialLinkRenderer: function (value, metaData, record) {
		return this.linkRenderer(SDBP.EnumMetadata.car.CarFilterType.constants.POTENTIAL_VOLUME_PLAN_POTENTIAL_CARS.name, value, record);
	},

	/**
	 *
	 * @param {String} value - potential volume value
	 * @param {Object} metaData
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemOTO} record
	 * @returns {String}
	 */
	potentialSumLinkRenderer: function (value, metaData, record) {
		return this.sumLinkRenderer(SDBP.EnumMetadata.car.CarFilterType.constants.POTENTIAL_VOLUME_PLAN_POTENTIAL_CARS.name, value, metaData);
	},
	/**
	 *
	 * @param {String} value - actual volume portion
	 * @param {Object} metaData
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemOTO} record
	 * @returns {String}
	 */
	davonIstLinkRenderer: function (value, metaData, record) {
		return this.linkRenderer(SDBP.EnumMetadata.car.CarFilterType.constants.POTENTIAL_VOLUME_PLAN_ACTUAL_PORTION_CARS.name, value, record);
	},

	/**
	 *
	 * @param {String} value - actual volume portion
	 * @param {Object} metaData
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemOTO} record
	 * @returns {String}
	 */
	davonIstSumLinkRenderer: function (value, metaData, record) {
		return this.sumLinkRenderer(SDBP.EnumMetadata.car.CarFilterType.constants.POTENTIAL_VOLUME_PLAN_ACTUAL_PORTION_CARS.name, value, metaData);
	},

	/**
	 *
	 * @param {String} value - actual volume value
	 * @param {Object} metaData
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemOTO} record
	 * @returns {String}
	 */
	actualVolumeLinkRenderer: function (value, metaData, record) {
		return this.linkRenderer(SDBP.EnumMetadata.car.CarFilterType.constants.POTENTIAL_VOLUME_PLAN_ACTUAL_CARS.name, value, record);
	},

	/**
	 *
	 * @param {String} value - actual volume value
	 * @param {Object} metaData
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemOTO} record
	 * @returns {String}
	 */
	actualVolumeSumLinkRenderer: function (value, metaData, record) {
		return this.sumLinkRenderer(SDBP.EnumMetadata.car.CarFilterType.constants.POTENTIAL_VOLUME_PLAN_ACTUAL_CARS.name, value, metaData);
	},

	onBeforeCarModelCellEdit: function () {
		return false;
	},

	editRateRenderer: function (value, metaData) {
		return (value === null) ? '' : Ext.util.Format.number(value, '0.00 %');
	},

	onCheckboxGroupChange: function () {
		let me = this,
			vm = me.getViewModel(),
			checkboxGroup = me.lookupReference('planningSectionListCheckBoxGroup');
		const values = checkboxGroup.getValue();
		const checkBoxGroupName = checkboxGroup.getId();
		const checkboxGroupValues = values[checkBoxGroupName]
		let currentSelectedList = checkboxGroupValues || []
		if (typeof checkboxGroupValues === 'string') {
			currentSelectedList = [checkboxGroupValues]
		}
		vm.set('currentSelectedList', currentSelectedList);
	},

	filterData: function () {
		this.readTotalData()
	}
});