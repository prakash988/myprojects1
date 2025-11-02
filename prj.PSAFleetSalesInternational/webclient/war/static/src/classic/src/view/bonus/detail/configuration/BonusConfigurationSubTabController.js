/**
 * Bonus Configuration Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 12.08.2021
 */
Ext.define('PSAFS.view.bonus.detail.configuration.BonusConfigurationSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.psafsBonusConfigurationSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RecordUtils',
		'Ext.util.Format',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.configuration.BonusCarModelItemITOModel',
		'PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel',
		'PSAFS.modelGen.bonus.configuration.BonusLevelITOModel',
		'PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel',
		'PSAFS.modelGen.bonus.configuration.ChangedBonusConfigurationDataITOModel',
		'PSAFS.view.bonus.detail.BonusMessageUtils'
	],

	bonusLevelShortcutLetterName: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabController.BONUS_LEVEL_SHORTCUT_LETTER_NAME,

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);
		let params = { bonusId: vm.get('bonusId') };

		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/readBonusConfigurationDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.bonus.configuration.BonusConfigurationDataOTO} */
				const data = result.data;

				if (result.success === true && data) {
					const bonusCarModelStore = vm.getStore('bonusCarModelStore'),
						bonusLevelStore = vm.getStore('bonusLevelStore');
					Ext.suspendLayouts();

					if (vm.get('activateEditModeOnFirstRefresh')) {
						vm.set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
						vm.set('activateEditModeOnFirstRefresh', false);
					}

					vm.set('bonusConfigurationSubTabData', data);

					bonusLevelStore.loadRawData(data.bonusLevelList);
					vm.set('bonusLevelStoreCount', bonusLevelStore.getCount());


					bonusCarModelStore.loadRawData(data.bonusCarModelList);
					vm.set('selectedBonusCarModelItem', null);
					me.lookupReference('carModelGridDeleteButton').hide();//external fix for behavior bug (HIDDEN not applying after refresh)

					const grid = v.lookupReference('bonusCarModelGrid');
					let columnsToRemove = grid.getHeaderContainer().query('[isBonusLevelColumn]');
					columnsToRemove.forEach((column) => {
						grid.getHeaderContainer().remove(column);
					});
					let bonusLevelStoreColumnCount = 0;
					data.bonusLevelList.forEach((bonusLevel) => {
						me.carModelListAddColumn(bonusLevel.bonusLevelIdent, bonusLevel.bonusLevelName, bonusLevel.bonusValue);
						bonusLevelStoreColumnCount++;
						// me.setValueToColumn(bonusLevel.bonusLevelIdent, bonusLevel.bonusValue);
					});

					grid.getView().refresh();

					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		const me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			});
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			bonusConfigurationSubTabData = vm.get('bonusConfigurationSubTabData'),
			url = 'bonus/updateConfigurationData.json';

		if (!v.down('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		if (!me.checkBonusLevelListValidity()) {
			return;
		}

		v.setLoading(true);

		/** @type{PSAFS.bonus.configuration.ChangedBonusConfigurationDataITO} */
		let params = BC.utils.RecordUtils.getByTOMetadata(bonusConfigurationSubTabData, PSAFS.modelGen.bonus.configuration.ChangedBonusConfigurationDataITOModel.metadata);
		params.bonusLevelList = me.getBonusListITO();

		if (bonusConfigurationSubTabData.viewBonusCarModelListPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			params.bonusCarModelList = me.getBonusCarModelITO();
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					const data = result.data;
					PSAFS.view.bonus.detail.BonusMessageUtils.showInvalidatedProfitabilityStudyDialog(data.invalidatedProfitabilityStudyList);
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					//me.onRefresh();
					v.fireEvent('datachanged', v);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	checkBonusLevelListValidity: function () {
		const me = this,
			vm = me.getViewModel(),
			bonusLevelStore = vm.getStore('bonusLevelStore'),
			bonusLevelList = bonusLevelStore.getData().items;

		if (bonusLevelStore.getCount() === 0) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabController.msg.warning.NO_BONUS_LEVEL);
			return false;
		}
		for (let i = 0; i < bonusLevelStore.getCount(); i++) {
			if (Ext.isEmpty(bonusLevelList[i].getData().bonusValue)) {
				BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabController.msg.warning.BONUS_LEVEL_MISSING_VALUE);
				return false;
			}
		}
		return true;
	},

	getBonusCarModelITO: function () {
		const me = this,
			vm = me.getViewModel(),
			bonusCarModelStore = vm.getStore('bonusCarModelStore');
		let carModelList = [];
		bonusCarModelStore.getData().items.forEach((carModel) => {
			carModelList.push(BC.utils.RecordUtils.getByTOMetadata(carModel.getData(), PSAFS.modelGen.bonus.configuration.BonusCarModelItemITOModel.metadata));
		});
		return carModelList;
	},

	onNewBonusLevel: function () {
		const bonusLevelStore = this.getStore('bonusLevelStore'),
			me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			bonusLevelLimit = vm.get('bonusConfigurationSubTabData.maximalBonusLevelCount'),
			m = PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata;

		v.setLoading(true);

		let params = {
			bonusId: vm.get('bonusConfigurationSubTabData.bonusId'),
			maxBonusLevel: (bonusLevelStore.getCount())
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/getBonusLevelForNew.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					const data = result.data;
					let newRecordData = {}, newRecord,
						lastRecord = bonusLevelStore.getAt(bonusLevelStore.getCount() - 1),
						newRecordDataVolumeFrom = (lastRecord)
							? (lastRecord.get(m.volumeTo.name)) ? lastRecord.get(m.volumeTo.name) + 1 : lastRecord.get(m.volumeFrom.name) + 1
							: 1;
					newRecordData.bonusLevelId = null;
					newRecordData.bonusLevelName = data.bonusLevelName;
					newRecordData.bonusLevelIdent = data.bonusLevelIdent;
					newRecordData.volumeFrom = newRecordDataVolumeFrom;
					newRecord = bonusLevelStore.getModel().create(newRecordData);
					bonusLevelStore.add(newRecord);
					if (lastRecord && !lastRecord.get(m.volumeTo.name)) {
						lastRecord.set(m.volumeTo.name, lastRecord.get(m.volumeFrom.name))
					}

					vm.set('selectedBonusLevelItem', newRecord);
					vm.set('bonusLevelStoreCount', bonusLevelStore.getCount());
					if (bonusLevelStore.getCount() >= bonusLevelLimit) {
						vm.set('bonusLevelGridCreateButtonDisabled', true);
					}
					me.carModelListAddColumn(newRecordData.bonusLevelIdent, newRecordData.bonusLevelName, bonusLevelStore.getCount() - 1);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onRemoveBonusLevel: function () {
		const me = this,
			vm = this.getViewModel(),
			bonusLevelStore = vm.getStore('bonusLevelStore'),
			selection = bonusLevelStore.getAt(bonusLevelStore.getCount() - 1),
			m = PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata;

		vm.set('selectedBonusLevelItem', selection);

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE,
			PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabController.REMOVE_LAST_ITEM_QUESTION,
			function (choice) {
				if (choice === 'yes') {
					if (selection) {
						bonusLevelStore.remove(selection);
						me.carModelListRemoveColumn(selection.get(m.bonusLevelIdent.name));
						if (bonusLevelStore.getCount()) {
							const record = bonusLevelStore.getAt(bonusLevelStore.getCount() - 1);
							record.set(m.volumeTo.name, null);
							vm.set('selectedBonusLevelItem', record);
						}
						vm.set('bonusLevelGridCreateButtonDisabled', false);
					}
				}
				vm.set('bonusLevelStoreCount', bonusLevelStore.getCount());
			});
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} e
	 */
	onBeforeBonusLevelCellEdit: function (editor, e) {
		const vm = this.getViewModel(),
			m = PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata;

		if (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
		if (e.column.dataIndex === m.volumeFrom.name) {
			if (this.getStore('bonusLevelStore').indexOf(e.record) > 0) {
				return false;
			}
		} else if (e.column.dataIndex === m.volumeTo.name) {
			if (!Ext.isEmpty(e.record.getData().volumeFrom) && e.record.getData().volumeFrom > 0) {
				let columnEditor = editor.getEditor(e.record, e.column).field;
				columnEditor.setMinValue(e.record.getData().volumeFrom);
			}
			let bonusLevelStore = vm.getStore('bonusLevelStore');
			if ((bonusLevelStore.indexOf(e.record) + 1) >= bonusLevelStore.getCount()) {
				return false;
			}
		}
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} e
	 */
	onBonusLevelCellEdit: function (editor, e) {
		let m = PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata,
			columnName;
		if (e.column.dataIndex === m.bonusValue.name) {
			columnName = e.record.get(m.bonusLevelIdent.name);
			this.setValueToColumn(columnName, e.value);
		}
		if (e.column.dataIndex === m.volumeTo.name) {
			this.fixBonusLevelColumnVolumeTo(e.record, e.value);
		}
	},

	onBonusCalculationTypeChange: function (cmp, value) {
		const v = this.getView();
		if (!Ext.isEmpty(value) && cmp.hasFocus) {
			this.validateCalculationType(value);
		}
	},

	clearBonusLevelGrid: function () {
		const me = this,
			vm = me.getViewModel(),
			m = PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata,
			gridStore = vm.getStore('bonusLevelStore'),
			carModelStore = vm.getStore('bonusCarModelStore');
		gridStore.getData().items.forEach((record) => {
			record.set(m.bonusValue.name, null);

			carModelStore.getData().items.forEach((carModel) => {
				carModel.set(record.get(m.bonusLevelIdent.name), null);
			});
		});
	},

	validateCalculationType: function (bonusCalculationType) {
		const me = this,
			vm = me.getViewModel(),
			v = this.getView();

		v.setLoading(true);

		let params = {
			bonusId: vm.get('bonusConfigurationSubTabData.bonusId'),
			bonusCalculationType: bonusCalculationType
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/validateBonusConfigurationAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					/** @param {PSAFS.bonus.configuration.BonusConfigurationValidationResultOTO} data */
					let data = result.data;
					if (data.success) {
						const actualBonusValueType = BC.utils.RecordUtils.idOf(vm.get('bonusConfigurationSubTabData.bonusValueType')),
							bonusCarModelStore = vm.getStore('bonusCarModelStore');
						if (actualBonusValueType !== data.bonusValueType) {
							me.clearBonusLevelGrid();
						}

						vm.set('bonusConfigurationSubTabData.bonusValueType', data.bonusValueType);
						vm.set('bonusConfigurationSubTabData.currentPaidVolumeFieldPermissionLevel', data.currentPaidVolumeFieldPermissionLevel);
						vm.set('bonusConfigurationSubTabData.pricePerCarFieldPermissionLevel', data.pricePerCarFieldPermissionLevel);
						vm.set('bonusConfigurationSubTabData.viewBonusCarModelListPermissionLevel', data.viewBonusCarModelListPermissionLevel);

						if (BC.EnumMetadata.permissionLevel.constants.HIDDEN.name === data.pricePerCarFieldPermissionLevel) {
							vm.set('bonusConfigurationSubTabData.pricePerCar', null);
						}
						if (BC.EnumMetadata.permissionLevel.constants.HIDDEN.name === data.viewBonusCarModelListPermissionLevel) {
							bonusCarModelStore.removeAll();
						}
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();

	},

	fixBonusLevelColumnVolumeTo: function (record, applicationToValue) {
		var store = this.getStore('bonusLevelStore'),
			index = store.indexOf(record) + 1,
			c = store.count(),
			r, v = applicationToValue + 1,
			bonusLevelGrid = this.getView().lookupReference('bonusLevelGrid'),
			m = PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata;

		for (let i = index; i < c; i++) {
			r = store.getAt(i);
			r.set(m.volumeFrom.name, v);
			if (r.get(m.volumeTo.name) >= v) {
				break;
			}
			if ((i + 1) >= c) {
				break;
			}
			r.set(m.volumeTo.name, v);
			bonusLevelGrid.items.items[i]
			v++;
		}
	},

	/**
	 * Set columns of the bonusCarModelGrid
	 * @param {string} fieldName
	 * @param {string|number} newValue
	 * @param {Object} [cmp]
	 * @private
	 */
	setValueToColumn: function (fieldName, newValue, cmp) {
		var store = this.getStore('bonusCarModelStore');

		store.each(
			/** @param {PSAFS.bonus.configuration.BonusCarModelItemOTO} record*/
			function (record) {
				record.set(fieldName, newValue);
			});
		if (Ext.isObject(cmp) && cmp.isVisible()) {
			store.fireEvent('refresh');
		}
	},

	bonusLevelValueColumnRenderer: function (value, metaData) {
		metaData.tdCls += ' bc-editable-cell'; // Add the "cellEditing" style to the cell
		if (Ext.isEmpty(value) || value == null) {
			return '';
		} else {
			const bonusCalculationType = this.getViewModel().get('bonusConfigurationSubTabData.bonusValueType');
			if (bonusCalculationType === PSAFS.EnumMetadata.bonus.BonusValueType.constants.PERCENTAGE.name) {
				return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
			} else {
				return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER + ' ' + this.getViewModel().get('bonusConfigurationSubTabData.currencySymbol'));
			}
		}
	},

	bonusCarModelValueColumnRenderer: function (value, metaData) {
		if (Ext.isEmpty(value) || value === 0) {
			return '';
		} else {
			const bonusCalculationType = this.getViewModel().get('bonusConfigurationSubTabData.bonusValueType');
			if (bonusCalculationType === PSAFS.EnumMetadata.bonus.BonusValueType.constants.PERCENTAGE.name) {
				return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
			} else {
				return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER + ' ' + this.getViewModel().get('bonusConfigurationSubTabData.currencySymbol'));
			}
		}
	},

	bonusLevelVolumeFromRenderer: function (value, metaData, record) {
		if (this.getStore('bonusLevelStore').indexOf(record) === 0) {
			metaData.tdCls += ' bc-editable-cell'; // Add the "cellEditing" style to the cell
		}
		return value;
	},

	bonusLevelVolumeToColumnRenderer: function (value, metaData, record) {
		const bonusLevelStore = this.getStore('bonusLevelStore');
		if ((bonusLevelStore.indexOf(record) + 1) < bonusLevelStore.getCount()) {
			metaData.tdCls += ' bc-editable-cell'; //Add the "cellEditing" style to the cells, but not to the last one
			return value;
		}
		return '  ...';   //last bonusLevel doesn't have any valueTo -> ew render three dots '...' (like and more)
	},

	/**
	 * Adds new column into car model grid, its model, updates grid.store.data
	 * @param columnName {String} column identifier
	 * @param columnLabel {String} column label name
	 * @param value {Number} value to set to row
	 * @private
	 */
	carModelListAddColumn: function (columnName, columnLabel, value = 0) {
		var model = PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel,
			grid = this.lookupReference('bonusCarModelGrid'),
			store = this.getStore('bonusCarModelStore'),
			column = this.getView().getDynamicBonusLevelColumnConfig(columnName, columnLabel);

		//update the model
		model.addFields([{ name: columnName, type: 'float' }]);

		// update existing records in the store
		store.each(function (record) {
			record.set(columnName, value);
			record.commit();
		});

		//update the grid
		grid.getHeaderContainer().add(column);
		grid.reconfigure();
		grid.getView().refresh();
	},

	/**
	 * Removes column from car model grid, its model, updates grid.store.data
	 * @param columnName {String} column identifier
	 * @private
	 */
	carModelListRemoveColumn: function (columnName) {
		var model = PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel,
			grid = this.lookupReference('bonusCarModelGrid'),
			column = grid.getHeaderContainer().down('[dataIndex=' + columnName + ']');

		//grid update
		if (column) {
			grid.getHeaderContainer().remove(column);
			grid.getView().refresh();
		}
		model.removeFields([columnName]);
		grid.reconfigure();
	},

	onNewCarModel: function () {
		this.recalculateExcludedList();
		this.getStore('carModelComboStore').removeAll();
		this.getView().getBonusNewDialog().show();
	},

	onCarModelRemove: function () {
		const me = this,
			vm = me.getViewModel(),
			bonusCarModelStore = vm.getStore('bonusCarModelStore'),
			selectedBonusCarModelItem = vm.get('selectedBonusCarModelItem');
		bonusCarModelStore.remove(selectedBonusCarModelItem);
		vm.set('selectedBonusCarModelItem', null);
		me.recalculateExcludedList();
	},

	getBonusListITO: function () {
		const me = this,
			vm = me.getViewModel(),
			bonusLevelStore = vm.getStore('bonusLevelStore');
		let bonusLevelList = [];
		bonusLevelStore.getData().items.forEach((bonusLevel) => {
			let bonusLevelITO = BC.utils.RecordUtils.getByTOMetadata(bonusLevel.getData(), PSAFS.modelGen.bonus.configuration.BonusLevelITOModel.metadata);
			bonusLevelList.push(bonusLevelITO);
		});
		return bonusLevelList;
	},

	getCarModelIdList: function () {
		const me = this,
			vm = me.getViewModel(),
			bonusCarModelStore = vm.getStore('bonusCarModelStore');
		let ids = [];
		bonusCarModelStore.getData().items.forEach((bonusCarModel) => {
			ids.push(bonusCarModel.getData().carModelId)
		});
		return ids;
	},

	onCreateNewCarModelDialog: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			selectedCarModel = v.getBonusNewDialog().down('bcComboBox').getSelection();
		v.setLoading(true);

		let params = {
			bonusId: vm.get('bonusConfigurationSubTabData.bonusId'),
			carModelId: selectedCarModel.getId(),
			bonusLevelList: me.getBonusListITO(),
			carModelIdList: me.getCarModelIdList()
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/getBonusCarModelItemForNewCarModel.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {PSAFS.bonus.configuration.BonusCarModelAdditionResultOTO}
					 */
					let data = result.data;

					//setting bonus level values
					const bonusLevelMetadata = PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata,
						bonusCarModelStore = vm.getStore('bonusCarModelStore'),
						bonusCarModelNewRecord = data.bonusCarModelItem,
						isRelevantCarModel = data.relevantCarModel,
						addFunction = () => {
							vm.getStore('bonusLevelStore').getData().items.forEach((record) => {
								bonusCarModelNewRecord[record.get(bonusLevelMetadata.bonusLevelIdent.name)] = record.get(bonusLevelMetadata.bonusValue.name);
							});
							//adding new row to store
							bonusCarModelStore.add(bonusCarModelNewRecord);

							me.recalculateExcludedList();
						};

					if (isRelevantCarModel) {
						addFunction();
					} else {
						BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabController.NEWMODELCONFIRMATIONMSG, function (button) {
							if (button === 'yes') {
								addFunction();
							}
						});
					}
				}
				v.getBonusNewDialog().hide();
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	recalculateExcludedList: function () {
		const me = this,
			vm = me.getViewModel(),
			bonusCarModelStore = vm.getStore('bonusCarModelStore');
		let excludedList = me.getIdsForSaveFromStore(bonusCarModelStore, 'carModelId');//adding newly added car model to excluded list
		vm.set('excludedCarModelIdList', excludedList);
	},

	onCancelCarModelDialog: function () {
		const me = this,
			v = me.getView();
		v.setLoading(false);
		v.getBonusNewDialog().hide();
	},

	getIdsForSaveFromStore: function (store, propertyName) {
		const result = []
		store.each(function (record) {
			result.push(record.get(propertyName));
		});
		return result;
	},

	targetVolumeRenderer: function (value, metaData) {
		metaData.tdCls += ' bc-editable-cell';
		return value;
	},

	targetVolumeSummaryRenderer: function (value) {
		if (!Ext.isEmpty(value) && value !== 0) {
			this.getViewModel().set('bonusConfigurationSubTabData.totalTargetVolume', value);
		}
		return value;
		// return Ext.String.format('{0}: {1}', PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.targetVolume.SUMMARYRENDERER, value);
	},

	onTotalTargetVolumeChange: function (cmp, value) {
		const me = this,
			m = PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel.metadata,
			vm = me.getViewModel(),
			bonusCarModelStore = vm.getStore('bonusCarModelStore');
		if (cmp.hasFocus && !Ext.isEmpty(value)) {
			bonusCarModelStore.getData().items.forEach((carModel) => {
				carModel.set(m.targetVolume.name, null);
			});
		}
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} e
	 */
	onBeforeBonusCarModelCellEdit: function (editor, e) {
		const vm = this.getViewModel(),
			m = PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel.metadata;

		if (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
		if (e.column.dataIndex === m.targetVolume.name) {
			return true;
		}
	}

});