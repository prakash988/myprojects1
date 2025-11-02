/**
 * Potential Volume Plan Section SubTab Controller
 *
 * @author solan
 * @since 14-Oct-21
 */
Ext.define('SDBP.view.planning.volume.potential.section.PotentialVolumePlanSectionSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPotentialVolumePlanSectionSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'Ext.util.Format',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelDataOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDealerConditionITOModel'
	],

	uses: [
		'BC.utils.TaskUtils',
		'SDBP.modelGen.planning.volume.potential.ChangedPotentialVolumePlanningSectionITOModel',
		'SDBP.modelGen.planning.volume.potential.NewPotentialVolumePlanningSectionITOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionCustomerCategoryConditionITOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionITOModel',
	],

	onRender: function () {
		this.getView().setLoading(true);
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		this.readSectionData();
	},

	/** @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionConditionsOTO} planningSectionConditions */
	setConditions: function (planningSectionConditions) {
		const vm = this.getViewModel();
		if (planningSectionConditions) {
			vm.set('importerArrivalDateCondition', planningSectionConditions.importerArrivalDateCondition);
			vm.set('stockArrivalDateCondition', planningSectionConditions.stockArrivalDateCondition);
			if (planningSectionConditions.importerArrivalDateCondition) {
				vm.set('importerArrivalComboStore', planningSectionConditions.importerArrivalDateCondition.availableComparisonOperatorList);
				vm.set('importerArrivalDateCondition.comparisonOperator', planningSectionConditions.importerArrivalDateCondition.availableComparisonOperatorList[0])
			}
			if (planningSectionConditions.stockArrivalDateCondition) {
				vm.set('stockArrivalComboStore', planningSectionConditions.stockArrivalDateCondition.availableComparisonOperatorList);
				vm.set('stockArrivalDateCondition.comparisonOperator', planningSectionConditions.stockArrivalDateCondition.availableComparisonOperatorList[0])
			}
			if (planningSectionConditions.nadinActionCondition) {
				vm.getStore('nadinActionListStore').loadRawData(planningSectionConditions.nadinActionCondition.conditionItemList);
			}
			if (planningSectionConditions.customerCategoryCondition) {
				vm.getStore('customerCategoryStore').loadRawData(planningSectionConditions.customerCategoryCondition.conditionItemList);
			}
		}
	},

	readSectionData: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			me = this,
			params = {},
			slaveTabMode = vm.get('slaveTabMode');
		let url;

		if (slaveTabMode === BC.utils.BehaviorUtils.modes.create) {
			params.potentialVolumePlanId = vm.get('potentialVolumePlanId');
			url = 'potentialVolume/readSectionDataForNew.json';
		} else {
			params.potentialVolumePlanningSectionId = vm.get('potentialVolumePlanningSectionId');
			url = 'potentialVolume/readSectionData.json';
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.potential.PotentialVolumePlanningSectionDataOTO} */
				const data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.getStore('carModelListStore').loadRawData(data.carModelData.carModelList)
						vm.set('carModelData', data.carModelData);
						const groupingFeature = v.down('sdbpPotentialVolumePlanGridPanel').getView().findFeature('grouping');
						if (groupingFeature) {
							if (data.carModelData.carBrandGroupingSupported) {
								groupingFeature.enable();
							} else {
								groupingFeature.disable();
							}
						}

						me.setConditions(data.planningSectionConditions)
						vm.set('sectionData', data)
						vm.notify();
						v.refreshMode();
					});
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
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
			? BC.utils.LinkUtils.generateLink(value, function () {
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

	editRateRenderer: function (value, metaData) {
		this.editRender(value, metaData, metaData.record.get(SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel.metadata.plannedVolumeRateFieldPermission.name));
		return (value === null) ? '' : Ext.util.Format.number(value, '0.00 %');
	},
	editValueRenderer: function (value, metaData) {
		return this.editRender(value, metaData, metaData.record.get(SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel.metadata.plannedVolumeValueFieldPermission.name));

	},

	editRender: function (value, metaData, permission) {
		if (permission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}
		return value;
	},

	onEdit: function () {
		this.getViewModel().set('slaveTabMode', BC.utils.BehaviorUtils.modes.edit);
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
		const me = this,
			vm = me.getViewModel();

		if (vm.isCreateMode()) {
			this.onClose();
		} else {
			vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
			vm.notify();
			this.onRefresh();
		}
	},

	onDelete: function () {
		const me = this;
		Ext.Msg.confirm(BC.i18n.text.common.dlg.warning.TITLE, SDBP.i18n.text.view.planning.volume.potential.msg.CONFIRMDELETE, function (choice) {
			if (choice === 'yes') {
				me.doDelete();
			}
		});
	},

	doDelete: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = {
				sectionId: vm.get('sectionData.potentialVolumePlanningSectionId'),
				changeTimestamp: vm.get('sectionData.changeTimestamp')
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'potentialVolume/deleteSection.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					if (v.hasListener('datachanged')) {
						const dataChangedArgs = {
							idValue: vm.get('sectionData.potentialVolumePlanningSectionId'),
							recordState: BC.utils.RecordUtils.recordState.DELETED
						};
						v.fireEvent('datachanged', dataChangedArgs);
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();

		this.onRefresh();
	},

	onSave: function () {
		const vm = this.getViewModel(),
			v = this.getView(),
			me = this,
			params = this.prepareSaveData(),
			isCreateMode = vm.isCreateMode(),
			url = isCreateMode
				? 'potentialVolume/createSection.json'
				: 'potentialVolume/modifySection.json',
			validate = {};

		validate.errorFlag = false;

		if (!this.lookupReference('sectionDataFormPanel').isValid()) {
			validate.errorFlag = true;
		}

		if (validate.errorFlag === true) {
			return;
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.potential.PotentialVolumePlanningSectionViewDescriptorOTO} */
				const data = result.data;

				if (result.success && data) {
					me.calculatePlanningSectionData(data.potentialBasedVolumePlanningSectionId, function () {
						v.setLoading(false);

						vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
						if (v.hasListener('datachanged')) {
							const dataChangedArgs = {
								idValue: data.potentialBasedVolumePlanningSectionId,
								descriptor: data,
								recordState: vm.isCreateMode() ? BC.utils.RecordUtils.recordState.INSERTED : BC.utils.RecordUtils.recordState.UPDATED
							};
							v.fireEvent('datachanged', dataChangedArgs);
						}
						vm.notify();
						v.refreshMode();
						if (!isCreateMode) {
							me.onRefresh();
						}
					})
				} else {
					v.setLoading(false);
				}
			}, function () {
				v.setLoading(false);
			})
			.done();
	},


	calculatePlanningSectionData: function (potentialVolumePlanningSectionId, finishCallback) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),

			params = {
				potentialVolumePlanningSectionId: potentialVolumePlanningSectionId,
			};

		v.setLoading(true);

		BC.utils.TaskUtils.runTaskProcess({
			renderTo: v.getEl(),
			requestConfig: {
				params: params,
				url: 'potentialVolume/calculatePotentialVolumePlanningSectionData.json',
			},
			tContext: vm.get('tContext'),
			refreshType: 'wait',
			finishCallbackFn: function (result, success) {
				if (Ext.isFunction(finishCallback)) {
					finishCallback(success);
				}
			}
		}, true);
	},

	onCreateSection: function () {
		this.getView().fireEvent('createSectionTab');
	},

	onCalculate: function () {
		const me = this,
			vm = this.getViewModel();

		this.calculatePlanningSectionData(vm.get('potentialVolumePlanningSectionId'), function () {
			me.onRefresh();
		});

	},

	prepareSaveData: function () {
		const vm = this.getViewModel(),
			/** @type SDBP.planning.volume.potential.PotentialVolumePlanningSectionDataOTO */
			sectionData = vm.get('sectionData'),
			/** @type SDBP.planning.volume.potential.NewPotentialVolumePlanningSectionITO */
			data = { ...vm.get('sectionData') };

		data.potentialVolumePlanId = vm.get('potentialVolumePlanId');
		data.carModelList = this.getStore('carModelListStore').getRange().map(carModel => {
			return {
				itemId: BC.utils.RecordUtils.idOf(carModel),
				plannedVolumeRate: carModel.get('plannedVolumeRate'),
				// plannedVolumeRate: carModel.get('plannedVolumeRate') || 100,
				plannedVolumeValue: carModel.get('plannedVolumeValue')
			}
		});
		/** @type SDBP.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTO */
		const importerArrivalDateCondition = vm.get('importerArrivalDateCondition');
		if (importerArrivalDateCondition && importerArrivalDateCondition.date && importerArrivalDateCondition.comparisonOperator) {
			importerArrivalDateCondition.date = BC.utils.DateUtils.formatDate(importerArrivalDateCondition.date, BC.utils.DateUtils.formats.SERVER);
			data.importerArrivalDateCondition = BC.utils.RecordUtils.getByTOMetadata(importerArrivalDateCondition, SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionITOModel.metadata);
		}
		/** @type SDBP.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTO */
		const stockArrivalDateCondition = vm.get('stockArrivalDateCondition');
		if (stockArrivalDateCondition && stockArrivalDateCondition.date && stockArrivalDateCondition.comparisonOperator) {
			stockArrivalDateCondition.date = BC.utils.DateUtils.formatDate(stockArrivalDateCondition.date, BC.utils.DateUtils.formats.SERVER);
			data.stockArrivalDateCondition = BC.utils.RecordUtils.getByTOMetadata(stockArrivalDateCondition, SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionITOModel.metadata);
		}
		if (sectionData.planningSectionConditions.nadinActionCondition && sectionData.planningSectionConditions.nadinActionCondition.assignmentType) {
			const store = vm.getStore('nadinActionListStore');
			const assignmentType = sectionData.planningSectionConditions.nadinActionCondition.assignmentType
			const nadinActionCondition = {
				assignmentType: assignmentType.data ? assignmentType.data : assignmentType,
				conditionItemList: BC.utils.RecordUtils.idsOf(store.data.items)
			}
			data.nadinActionCondition = BC.utils.RecordUtils.getByTOMetadata(nadinActionCondition, SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionCustomerCategoryConditionITOModel.metadata)
		}
		if (sectionData.planningSectionConditions.customerCategoryCondition && sectionData.planningSectionConditions.customerCategoryCondition.assignmentType) {
			const store = vm.getStore('customerCategoryStore');
			const assignmentType = sectionData.planningSectionConditions.customerCategoryCondition.assignmentType
			const customerCategoryCondition = {
				assignmentType: assignmentType.data ? assignmentType.data : assignmentType,
				conditionItemList: BC.utils.RecordUtils.idsOf(store.data.items)
			}
			data.customerCategoryCondition = BC.utils.RecordUtils.getByTOMetadata(customerCategoryCondition, SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionCustomerCategoryConditionITOModel.metadata)
		}
		if (sectionData.planningSectionConditions.sellingDealerCondition && sectionData.planningSectionConditions.sellingDealerCondition.assignmentType) {
			const sellingDealerCondition = {
				assignmentType: BC.utils.RecordUtils.idOf(sectionData.planningSectionConditions.sellingDealerCondition.assignmentType),
				conditionItemList: BC.utils.RecordUtils.idsOf(vm.get('sectionData.planningSectionConditions.sellingDealerCondition.conditionItemList'))
			}
			data.sellingDealerCondition = BC.utils.RecordUtils.getByTOMetadata(sellingDealerCondition, SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDealerConditionITOModel.metadata)
		}
		if (sectionData.planningSectionConditions.supplierDealerCondition && sectionData.planningSectionConditions.supplierDealerCondition.assignmentType) {
			const supplierDealerCondition = {
				assignmentType: BC.utils.RecordUtils.idOf(sectionData.planningSectionConditions.supplierDealerCondition.assignmentType),
				conditionItemList: BC.utils.RecordUtils.idsOf(vm.get('sectionData.planningSectionConditions.supplierDealerCondition.conditionItemList'))
			}
			data.supplierDealerCondition = BC.utils.RecordUtils.getByTOMetadata(supplierDealerCondition, SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDealerConditionITOModel.metadata)
		}

		const metadata = vm.isCreateMode()
			? SDBP.modelGen.planning.volume.potential.NewPotentialVolumePlanningSectionITOModel.metadata
			: SDBP.modelGen.planning.volume.potential.ChangedPotentialVolumePlanningSectionITOModel.metadata;

		return BC.utils.RecordUtils.getByTOMetadata(data, metadata);
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} object
	 */
	onBeforeCarModelCellEdit: function (editor, object) {
		const vm = this.getViewModel(),
			fieldName = object.field,
			recordData = object.record.data;

		if (vm.get('slaveTabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		} else if (object && recordData && recordData[`${fieldName}FieldPermission`] !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			return false;
		} else {
			return true;
		}
	},

	prepareCarModalList: function () {
		const vm = this.getViewModel();
		const carModelListStoreData = vm.getStore('carModelListStore').getData()
		/** @type {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemITO[]} */
		const updatedList = []
		if (carModelListStoreData) {
			carModelListStoreData.items.forEach((item) => {
				/** @type {SDBP.planning.volume.potential.PotentialVolumePlanCarModelItemOTO} */
				const data = item.data
				updatedList.push({
					itemId: data.carModelId,
					plannedVolumeRate: data.plannedVolumeRate,
					plannedVolumeValue: data.plannedVolumeValue
				})
			})
		}

		return updatedList;
	},

	onRadioChange: function (thiEl, newVal, oldVal) {
		if (newVal.id && oldVal.id) {
			const v = this.getView(),
				vm = this.getViewModel(),
				me = this,
				params = {
					potentialVolumePlanId: vm.get('potentialVolumePlanId'),
					potentialVolumePlanningSectionId: vm.get('sectionData').potentialVolumePlanningSectionId,
					planningSectionType: newVal.id,
					carModelItemList: this.prepareCarModalList()
				};
			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'potentialVolume/getChangedPotentialVolumePlanningSectionData.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					/** @type {SDBP.planning.volume.potential.ChangedPotentialVolumePlanningSectionDataOTO} */
					const data = result.data;
					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('sectionData.planningSectionConditions', data.planningSectionConditions)
							vm.set('carModelData', data.carModelData);

							const groupingFeature = v.down('sdbpPotentialVolumePlanGridPanel').getView().findFeature('grouping');
							if (groupingFeature) {
								if (data.carModelData.carBrandGroupingSupported) {
									groupingFeature.enable();
								} else {
									groupingFeature.disable();
								}
							}

							vm.getStore('carModelListStore').loadRawData(data.carModelData.carModelList);
							me.setConditions(data.planningSectionConditions);
							// solan 19-Oct-21 13:43 Problem with load data to store for DateConditions
							vm.notify();
							v.refreshMode();
						});
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onShowSearchCustomerCategory: function (multiSelector) {
		const vm = this.getViewModel(),
			store = vm.getStore('customerCategorySearchStore');

		multiSelector.onShowSearch.call(multiSelector);
		if (store) {
			this.loadCustomerCategorySearchStore(multiSelector.searchPopup);
		}
	},

	loadCustomerCategorySearchStore: function (searchPopup) {
		const me = this,
			vm = me.getViewModel(),
			customerCategoryStore = vm.getStore('customerCategoryStore'),
			customerCategorySearchStore = vm.getStore('customerCategorySearchStore'),
			params = {
				potentialVolumePlanId: vm.get('potentialVolumePlanId')
			};

		searchPopup.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'potentialVolume/getAvailableCustomerCategoryList.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				let data = result.data,
					searchGrid = me.getView().down('[reference=customerCategoryMultiSelector] [reference=searchGrid]');

				if (result.success && result.data) {
					customerCategorySearchStore.setRoot({ childrenList: data, expanded: true });
					searchGrid.expandAll();

					customerCategoryStore.each(rec => {
						let searchRec = customerCategorySearchStore.getById(rec.data.id);
						if (searchRec) {
							searchPopup.items.getAt(0).getView().setChecked(searchRec, true);
						}
					});
				}
			})
			.always(searchPopup.setLoading.bind(searchPopup, false))
			.done();
	},


	removeAllSelectedItemsInStore: function (nameStore, recordId) {
		if (recordId === SDBP.EnumMetadata.common.ConditionAssignmentType.constants.IGNORE.name) {
			this.getViewModel().getStore(nameStore).removeAll();
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onSelectConditionAssigmentNadin: function (combo, record) {
		const me = this;
		if (combo.hasFocus && record.id === SDBP.EnumMetadata.common.ConditionAssignmentType.constants.IGNORE.name) {
			me.removeAllSelectedItemsInStore('nadinActionListStore', record.id)
		}

	},

	onSelectConditionAssigmentCustomer: function (ctrl, record) {
		if (record) {
			this.removeAllSelectedItemsInStore('customerCategoryStore', record.id)
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onSelectConditionSellingDealer: function (combo, record) {
		const me = this,
			vm = me.getViewModel();
		if (combo.hasFocus && record.id === SDBP.EnumMetadata.common.ConditionAssignmentType.constants.IGNORE.name) {
			vm.set('sectionData.planningSectionConditions.sellingDealerCondition.conditionItemList', [])
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onSelectConditionSupplierDealer: function (combo, record) {
		const me = this,
			vm = me.getViewModel();
		if (combo.hasFocus && record.id === SDBP.EnumMetadata.common.ConditionAssignmentType.constants.IGNORE.name) {
			vm.set('sectionData.planningSectionConditions.supplierDealerCondition.conditionItemList', [])
		}
	},

	onCarModelCellEdit: function (editor, cell) {
		const metadata = SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel.metadata;
		const potentialValue = cell.record.data[metadata.potentialVolumeValue.name];
		if (cell.field === metadata.plannedVolumeRate.name) {
			const updatedValue = potentialValue ? +cell.value * +potentialValue / 100 : 0;
			cell.record.set(metadata.plannedVolumeValue.name, updatedValue);
		} else if (cell.field === metadata.plannedVolumeValue.name) {
			const updatedValue = potentialValue ? +cell.value * 100 / +potentialValue : 0;
			cell.record.set(metadata.plannedVolumeRate.name, updatedValue);
		}
	},


});
