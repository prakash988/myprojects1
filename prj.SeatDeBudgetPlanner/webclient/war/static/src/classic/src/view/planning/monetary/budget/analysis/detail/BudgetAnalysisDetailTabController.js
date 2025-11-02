/**
 * BudgetAnalysis Detail Tab Controller
 *
 * @author rulda
 * @since 9/4/2021
 */
Ext.define('SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpBudgetAnalysisDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.NumberUtils',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisITOModel',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisPromoteActionItemOTOModel',
		'SDBP.modelGen.budget.analysis.ChangedBudgetAnalysisITOModel',
		'SDBP.modelGen.budget.analysis.NewBudgetAnalysisITOModel'
	],

	onRender: function () {
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		this.readDetailData();
	},

	onActivate: function () {
		this.ensureChartData();
	},

	onBeforedestroy: function () {
		this.rollbackTransactionIfExists(null, false, false);
	},

	readDetailData: function () {
		const me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			isCreate = vm.isCreateMode(),
			isCopy = vm.isCopy(),
			budgetAnalysisId = vm.get('budgetAnalysisId'),
			sourceCopyBudgetAnalysisId = vm.get('sourceCopyBudgetAnalysisId'),
			budgetAnalysisType = vm.get('budgetAnalysisType'),
			url = isCreate
				? 'budget/readBudgetAnalysisDetailForNew.json'
				: 'budget/readBudgetAnalysisDetail.json',
			params = isCreate
				? isCopy
					? { budgetAnalysisId: sourceCopyBudgetAnalysisId }
					: { budgetAnalysisType: budgetAnalysisType }
				: { budgetAnalysisId: budgetAnalysisId };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.budget.analysis.BudgetAnalysisDetailOTO} */
				const data = result.data;
				if (result.success && data) {

					// remove focus from control to prevent raise unwanted change event
					if (document.activeElement && document.activeElement.blur) {
						document.activeElement.blur();
					}

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('detailData', data);
						v.down('sdbpBudgetAnalysisGrid').getStore().loadRawData(data.promoteActionList);
						vm.getStore('customerCategoryStore').loadRawData(data.customerCategoryList);
						vm.getStore('carModelStore').loadRawData(data.carModelList);
						vm.set('budgetAnalysisId', data.budgetAnalysisId);
						vm.set('budgetAnalysisTransactionId', data.transactionId);
						vm.notify();

						if (!v.down('bcFormPanel').isValid()) {
							v.lookupReference('filterButton').setDisabled(true);
						}

						me.generatePromoteActionTypeBudgetGroupCheckboxes(data.promoteActionTypeBudgetGroupList);
						me.newChartData(data.budgetAnalysisData);
					});
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @param {SDBP.budget.analysis.BudgetAnalysisPromoteActionTypeBudgetGroupOTO[]} list
	 */
	generatePromoteActionTypeBudgetGroupCheckboxes: function (list) {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			checkboxGroup = v.lookupReference('promoteActionTypeBudgetGroupListContainer'),
			cmpList = [],
			checkedIds = [];
		checkboxGroup.removeAll();
		list.forEach((item) => {
			cmpList.push({
				boxLabel: item.text,
				inputValue: item.id,
				checked: item.selected,
				bind: {
					disabled: '{promoteActionTypeBudgetCheckboxDisabled}'
				}
			});
			if (item.selected) {
				checkedIds.push(item.id);
			}
		});

		vm.set('promoteActionTypeBudgetGroupIdList', checkedIds);
		if (!Ext.isEmpty(cmpList)) {
			checkboxGroup.add(cmpList);
		}
	},

	/** @private
	 * @return {SDBP.budget.analysis.BudgetAnalysisDetailOTO}
	 */
	getBudgetAnalysisDetailOTO: function () {
		const vm = this.getViewModel(),

			/** @type  {SDBP.budget.analysis.BudgetAnalysisDetailOTO } */
			record = vm.get('detailData');

		record.transactionId = vm.get('budgetAnalysisTransactionId');
		record.budgetAnalysisId = vm.get('budgetAnalysisId');

		//carModelList
		let store = vm.getStore('carModelStore'),
			arr = [];

		store.each(function (rec) {
			arr.push(rec.data)
		});
		record.carModelList = BC.utils.RecordUtils.idsOf(arr);

		//customerCategoryList
		store = vm.getStore('customerCategoryStore');
		arr = [];
		store.each(function (rec) {
			arr.push(rec.data)
		});
		record.customerCategoryList = BC.utils.RecordUtils.idsOf(arr);


		record.promoteActionTypeBudgetGroupList = vm.get('promoteActionTypeBudgetGroupIdList');

		return record;
	},

	onSave: function () {
		const v = this.getView();
		if (v.down('bcFormPanel').isValid()) {
			const me = this,
				vm = me.getViewModel(),
				isCreate = vm.isCreateMode(),

				/** @type  {SDBP.budget.analysis.BudgetAnalysisDetailOTO } */
				record = this.getBudgetAnalysisDetailOTO();

			const url = isCreate
				? 'budget/createBudgetAnalysis.json'
				: 'budget/modifyBudgetAnalysis.json',

				/** @type { SDBP.budget.analysis.NewBudgetAnalysisITO | SDBP.budget.analysis.ChangedBudgetAnalysisITOModel } */
				params = isCreate
					? BC.utils.RecordUtils.getByTOMetadata(record, SDBP.modelGen.budget.analysis.NewBudgetAnalysisITOModel.metadata)
					: BC.utils.RecordUtils.getByTOMetadata(record, SDBP.modelGen.budget.analysis.ChangedBudgetAnalysisITOModel.metadata);

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: url,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					if (result.success) {
						if (isCreate) {
							vm.set("budgetAnalysisId", result.data.id);
						}
						vm.set('budgetAnalysisTransactionId', null);

						me.fireDataChangedEvent(vm.get('budgetAnalysisId'), isCreate ? BC.utils.RecordUtils.recordState.INSERTED : BC.utils.RecordUtils.recordState.UPDATED);

						vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					} else {
						v.setLoading(false);
					}
				}, function () {
					v.setLoading(false);
				})
				.done();
		}
	},

	onEditCancel: function () {
		const me = this,
			v = this.getView();
		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				v.setLoading(true);
				me.rollbackTransactionIfExists(function () {
					const vm = me.getViewModel();

					if (vm.isCreateMode()) {
						me.onClose();
					} else {
						vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					}
				}, false);
			}
		});
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			params = {
				budgetAnalysisId: vm.get('budgetAnalysisId'),
				changeTimestamp: vm.get('detailData.changeTimestamp')
			};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading(true);
				me.rollbackTransactionIfExists(function () {
					BC.utils.RequestUtils
						.ajax({
							url: 'budget/deleteBudgetAnalysis.json',
							tContext: vm.get('tContext'),
							params: BC.utils.RequestUtils.encodeRequestParams(params)
						})
						.then(function (result) {
							me.fireDataChangedEvent(id, BC.utils.RecordUtils.recordState.DELETED)
							if (result.success) {
								SDBP.MainTabPanel.remove(SDBP.MainTabPanel.getActiveTab())
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}, false);
			}
		});
	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel();

		this.ensureTransaction(function () {
			vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
		});
	},

	/**
	 * if transaction doesnt exists, create a new one
	 * @private
	 * @param {function} callback
	 * @param {Boolean} [force=false]
	 */
	ensureTransaction: function (callback, force = false) {
		const me = this,
			vm = me.getViewModel(),
			v = this.getView();

		if (force || vm.get('budgetAnalysisTransactionId') == null) {
			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'budget/startBudgetAnalysisTransaction.json',
					params: { budgetAnalysisId: vm.get('budgetAnalysisId') },
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					const data = result.data;

					if (result.success) {
						if (data && data.transactionId) {
							vm.set('budgetAnalysisTransactionId', data.transactionId);

							if (typeof callback === "function") {
								callback();
							}

							if (data.reloadRequired) {
								vm.notify();
								me.onRefresh();
							} else {
								v.setLoading(false);
							}
						} else {
							throw 'Request result for "startBudgetAnalysisTransaction": Missing "data.transactionId"';
						}
					}
				})

				//.always(v.setLoading.bind(v, false))
				.done();
		} else {
			if (typeof callback === "function") {
				callback();
			}
		}
	},

	rollbackTransactionIfExists: function (onSuccess, handleLoading = true, useTContext = true) {
		const me = this,
			vm = me.getViewModel(),
			v = this.getView(),
			transactionId = vm.get('budgetAnalysisTransactionId');

		if (transactionId != null) {
			if (handleLoading) {
				v.setLoading(true);
			}

			BC.utils.RequestUtils
				.ajax({
					url: 'budget/rollbackBudgetAnalysisTransaction.json',
					params: {
						budgetAnalysisId: vm.get('budgetAnalysisId'),
						transactionId: transactionId
					},
					tContext: useTContext ? vm.get('tContext') : undefined
				})
				.then(function (result) {
					if (useTContext) {
						if (result.success) {
							vm.set('budgetAnalysisTransactionId', null);
						}

						if (typeof onSuccess === "function") {
							onSuccess();
						}
					}
				})
				.always(function () {
					if (useTContext && handleLoading) {
						v.setLoading(false);
					}
				})
				.done();
		} else {
			if (typeof onSuccess === "function") {
				onSuccess();
			}
		}
	},

	fireDataChangedEvent: function (id, state) {
		const v = this.getView();
		if (v.hasListener('datachanged')) {
			const dataChangedArgs = {
				idValue: id,
				recordState: state
			};
			v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
		}
	},

	/** @private */
	getNumber: function (max = 10000) {
		return Math.ceil(Math.random() * max);
	},

	/** @private */
	getString: function () {
		return Math.random().toString(36).replace(/[^a-z]+/g, '').substr(0, 5);
	},

	/** @private
	 * @returns {SDBP.budget.analysis.BudgetAnalysisChartValueOTO} */
	getChartValue: function () {
		/** @type {SDBP.budget.analysis.BudgetAnalysisChartValueOTO} */
		return {
			label: this.getString(),
			referenceValue: this.getNumber(),
			value: this.getNumber()
		};
	},

	showPromoteActionDialog: function () {
		const me = this;
		this.ensureTransaction(function () {
			const dlg = me.getView().getPromoteActionBrowseGridDialog();
			dlg.show();
		});
	},

	getCalculateData: function () {
		const me = this,
			v = this.getView(),
			vm = this.getViewModel();

		if (v.down('bcFormPanel').isValid()) {

			const params = BC.utils.RecordUtils.getByTOMetadata(
				this.getBudgetAnalysisDetailOTO(),
				SDBP.modelGen.budget.analysis.BudgetAnalysisITOModel.metadata);
			params.budgetAnalysisId = vm.get('budgetAnalysisId');
			params.budgetAnalysisType = vm.get('detailData.budgetAnalysisType.id')

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'budget/calculateBudgetAnalysisData.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					if (result.success) {
						me.newChartData(result.data);
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		}
	},

	getNumberFormatBasedOnKPI: function () {
		let kpiSelected = this.getView().query('bcKeyValueCombo[name=' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.kpiType.name + ']')[0].getValue();
		if (kpiSelected === SDBP.EnumMetadata.budget.BudgetAnalysisKpiType.constants.CAR_COUNT.name || kpiSelected === SDBP.EnumMetadata.budget.BudgetAnalysisKpiType.constants.PENETRATION_CAR_COUNT.name || kpiSelected === SDBP.EnumMetadata.budget.BudgetAnalysisKpiType.constants.TOTAL_AMOUNT.name) {
			return BC.utils.NumberUtils.formats.INTEGER;
		} else {
			return BC.utils.NumberUtils.formats.DECIMAL;
		}
	},

	/** @private
	 * @param item {SDBP.budget.analysis.BudgetAnalysisChartValueOTO}
	 * @param type {SDBP.budget.analysis.BudgetAnalysisTargetType}
	 */
	mapChartItem: function (item, type) {
		item.sourceValue = item.sourceValue || 0;
		item.targetValue = item.targetValue || 0;
		let format = this.getNumberFormatBasedOnKPI();

		item.tooltip = item.label + ' - A: ' + BC.utils.CommonUtils.numberFormat(item.sourceValue, format) + ' B: ' + BC.utils.CommonUtils.numberFormat(item.targetValue, format);

		return item;
	},

	/** @private */
	newChartData: function (data) {
		const vm = this.getViewModel();
		vm.set('computedData', data);
		vm.set('chartData', null);
		this.ensureChartData();
	},
	/** @private */
	ensureChartData: function () {
		const v = this.getView(),
			vm = this.getViewModel();

		if (v.isHidden() || vm.get('chartData') != null || vm.get('computedData') == null) {
			return;
		}

		this.setChartData();
	},

	/** @private */
	setChartData: function () {
		const me = this,
			vm = this.getViewModel();

		/** @type {SDBP.budget.analysis.BudgetAnalysisDataOTO} */
		const computedData = vm.get('computedData');
		if (computedData && computedData.valueList) {
			/** @type {SDBP.budget.analysis.BudgetAnalysisChartValueOTO[]} */
			const chartData = computedData.valueList,
				/** @type {SDBP.budget.analysis.BudgetAnalysisTargetType} */
				type = computedData.targetType;
			if (Ext.isArray(chartData)) {

				const mapped = chartData.map(function (item) {
					return me.mapChartItem(item, type)
				}).reverse();

				this.setChartStore(mapped, [this.mapChartItem(computedData.totalValue, type)]);
			}
		}
	},

	/** @private
	 * @param {SDBP.budget.analysis.BudgetAnalysisChartValueOTO[]} chart1Data
	 * @param {SDBP.budget.analysis.BudgetAnalysisChartValueOTO[]} chart2Data */
	setChartStore: function (chart1Data, chart2Data) {
		const vm = this.getViewModel(),
			chartStore = vm.get('chartStore'),
			chartStore2 = vm.get('chartStore2');

		vm.set('chartData', chart1Data);
		chartStore.setData(chart1Data);
		chartStore2.setData(chart2Data);
	},

	/** @private
	 * @param {BC.component.form.ComboBox} ctrl
	 * @param {function(SDBP.budget.analysis.BudgetAnalysisDetailOTO)} callback
	 */
	changeDetailData: function (ctrl, callback) {
		if (ctrl.hasFocus) {
			const vm = this.getViewModel(),
				record = vm.get('detailData');
			callback(record);

			vm.set('detailData', record);

			this.invalidateChart();
		}
	},

	onPromoteActionCheckboxGroupChange: function (ctrl) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			sourceMonetaryBasisType = v.query('bcKeyValueCombo[name=' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType.name + ']')[0],
			targetMonetaryBasisType = v.query('bcKeyValueCombo[name=' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + ']')[0],
			monetaryBasisTypeStore = vm.get('monetaryBasisTypeStore')
		sourceMonetaryBasisType.reset();
		targetMonetaryBasisType.reset();
		let checkedIds = [];
		ctrl.getChecked().forEach((item) => {
			checkedIds.push(item.inputValue);
		});
		vm.set('promoteActionTypeBudgetGroupIdList', JSON.stringify(checkedIds));
		monetaryBasisTypeStore.reload({
			params: {
				budgetAnalysisType: vm.get('detailData.budgetAnalysisType.id'),
				promoteActionTypeBudgetGroupIdList: checkedIds
			}
		});
		this.changeDetailData(ctrl, function (record) {
			record.sourceMonetaryBasisType = null;
			record.targetMonetaryBasisType = null;
		});
	},

	onSelectCarBrand: function (ctrl) {
		const me = this;
		this.changeDetailData(ctrl, function (record) {
			record.carModel = null;
			record.sourceBaselineBudget = null;
			record.targetBaselineBudget = null;
			me.reloadBudgetAnalysisGridStore();
		});
	},

	onSelectPlanningYear: function (ctrl) {
		const vm = this.getViewModel();
		this.changeDetailData(ctrl, function (record) {
			vm.getStore('customerCategoryStore').removeAll();
			record.customerCategoryList = null;
			record.carModel = null;
			record.sourceVolumeBasisVersion = null;
			record.targetVolumeBasisVersion = null;
			record.sourceBaselineBudget = null;
			record.targetBaselineBudget = null;
			record.sourceDataSourceType = null;
			record.targetDataSourceType = null;
		});
	},

	onSelectSourceVolumeBasisVersion: function (ctrl) {
		const vm = this.getViewModel();
		this.changeDetailData(ctrl, function (record) {
			record.sourceDataSourceType = null;
			record.customerCategoryList = null;
			record.carModel = null;
			vm.getStore('customerCategoryStore').removeAll();
		});
	},

	onSelectTargetVolumeBasisVersion: function (ctrl) {
		const vm = this.getViewModel();
		this.changeDetailData(ctrl, function (record) {
			record.targetDataSourceType = null;
			record.customerCategoryList = null;
			record.carModel = null;
			vm.getStore('customerCategoryStore').removeAll();
		});
	},

	/** @private */
	getBaselineBudgetBehavior: function (detailLevel, selected) {

		const selectedLevelsHidden = selected && selected.data && selected.data.baselineBudgetFieldPermissionLevel
			? selected.data.baselineBudgetFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
			: null;

		return selectedLevelsHidden === true ? BC.utils.BehaviorUtils.behaviors.HIDDEN : BC.utils.BehaviorUtils.behaviors.ENABLED;
	},

	onSelectSourceMonetaryBasisType: function (ctrl) {
		const me = this,
			vm = me.getViewModel();
		this.changeDetailData(ctrl,
			/** @param {SDBP.budget.analysis.BudgetAnalysisDetailOTO} record */
			function (record) {
				record.sourceBaselineBudget = null;
				record.sourcePenetrationPercentage = null;
				if (record.sourceMonetaryBasisType) {
					const volumeBasisVersionFieldPermissionLevel = (record.sourceMonetaryBasisType.isModel)
						? record.sourceMonetaryBasisType.get(SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name)
						: record.sourceMonetaryBasisType.volumeBasisVersionFieldPermissionLevel;
					if (volumeBasisVersionFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
						record.sourceVolumeBasisVersion = null;
						record.sourceDataSourceType = null;
						record.carModel = null;
						vm.getStore('customerCategoryStore').removeAll();
					}
				}
			});
		vm.set('penetrationPercentageFieldBehaviour', vm.get('detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.penetrationPercentageFieldPermissionLevel.name));
	},

	onSelectTargetMonetaryBasisType: function (ctrl) {
		const me = this,
			vm = me.getViewModel();
		this.changeDetailData(ctrl,
			/** @param {SDBP.budget.analysis.BudgetAnalysisDetailOTO} record */
			function (record) {
				record.targetBaselineBudget = null;
				record.targetPenetrationPercentage = null;
				if (record.targetMonetaryBasisType) {
					const volumeBasisVersionFieldPermissionLevel = (record.targetMonetaryBasisType.isModel)
						? record.targetMonetaryBasisType.get(SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name)
						: record.targetMonetaryBasisType.volumeBasisVersionFieldPermissionLevel;
					if (volumeBasisVersionFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
						record.targetVolumeBasisVersion = null;
						record.targetDataSourceType = null;
						record.carModel = null;
						vm.getStore('customerCategoryStore').removeAll();
					}
				}
			});
		vm.set('penetrationPercentageFieldBehaviour', vm.get('detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.penetrationPercentageFieldPermissionLevel.name));
	},

	onSelectSourceDataSourceType: function (ctrl) {
		const vm = this.getViewModel();
		this.changeDetailData(ctrl, function (record) {
			record.customerCategoryList = null;
			record.carModel = null;
			vm.getStore('customerCategoryStore').removeAll();
		});
	},

	onSelectTargetDataSourceType: function (ctrl) {
		const vm = this.getViewModel();
		this.changeDetailData(ctrl, function (record) {
			record.customerCategoryList = null;
			record.carModel = null;
			vm.getStore('customerCategoryStore').removeAll();
		});
	},

	onSelectCarModel: function (ctrl) {
		this.changeDetailData(ctrl, function (record) {
			//record.groupingType = null;
		});
	},

	onCustomerCategoryHide: function (ctrl) {
		this.invalidateChart();
		/*this.changeDetailData(ctrl, function (record) {
			//record.groupingType = null;
		});*/
	},

	onSelectPromoteActionVersionSelectionType: function (ctrl) {
		const me = this,
			vm = this.getViewModel();

		this.changeDetailData(ctrl, function (record) {
			record.customerCategoryList = null;
			record.carModel = null;
			vm.getStore('customerCategoryStore').removeAll();
			me.reloadBudgetAnalysisGridStore();
		});
	},

	onSelectGroupingType: function (combobox, record) {
		const vm = this.getViewModel();

		this.changeDetailData(combobox, function (record) {
			if (record.groupingType) {
				if (record.groupingType.isModel && record.groupingType.get('carModelFieldPermissionLevel') === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					record.carModelList = null;
					vm.getStore('carModelStore').removeAll();
				}
				if (record.groupingType.isModel && record.groupingType.get('customerCategoryPermissionLevel') === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					record.customerCategoryList = null;
					vm.getStore('customerCategoryStore').removeAll();
				}
			}
		});
	},

	onChangeValidSince: function (ctrl) {
		const me = this;
		this.changeDetailData(ctrl, function (record) {
			record.validSince = ctrl.value;
			me.reloadBudgetAnalysisGridStore();
		});

	},

	onChangeValidUntil: function (ctrl) {
		const me = this;
		this.changeDetailData(ctrl, function (record) {

			record.validUntil = ctrl.value instanceof Date
				? new Date(ctrl.value.getFullYear(), ctrl.value.getMonth() + 1, 0)  // last day of month
				: ctrl.value;

			me.reloadBudgetAnalysisGridStore();
		});
	},

	/**
	 * @param {BC.component.form.ComboBox | null} ctrl
	 */
	invalidateChart: function (ctrl = null) {
		if (ctrl == null || ctrl.hasFocus) {
			this.setChartStore(null, null);
		}
	},

	onPromoteActionBrowseGridDialogShow: function () {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'budget/startBudgetAnalysisAvailablePromoteActionSelectionTransaction.json',
				params: {
					budgetAnalysisId: vm.get('budgetAnalysisId'),
					budgetAnalysisTransactionId: vm.get('budgetAnalysisTransactionId'),
					carBrand: vm.get('detailData.carBrand.id'),
					validSince: vm.get('detailData.validSince'),
					validUntil: vm.get('detailData.validUntil')
				},
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;

				if (result.success) {
					if (data && data.id) {
						vm.set('budgetAnalysisDialogTransactionId', data.id);
						vm.set('gridConfigCode', 'DEFAULT');
						vm.notify();
						vm.getStore('promoteActionDialogGridStore').load();
					} else {
						throw 'Request result for "startBudgetAnalysisAvailablePromoteActionSelectionTransaction": Missing "data.transactionId"';
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onPromoteActionGridCheckChange: function (el, rowIndex, checked, record, e, eOpts) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = (checked === true) ? 'budget/selectBudgetAnalysisAvailablePromoteAction.json' : 'budget/deselectBudgetAnalysisAvailablePromoteAction.json'

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: {
					budgetAnalysisId: vm.get('budgetAnalysisId'),
					budgetAnalysisTransactionId: vm.get('budgetAnalysisTransactionId'),
					transactionId: vm.get('budgetAnalysisDialogTransactionId'),
					promoteActionId: record.data.promoteActionId
				},
				tContext: vm.get('tContext')
			})
			.then(function (result) {

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onPromoteActionDialogSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'budget/commitBudgetAnalysisAvailablePromoteActionSelectionTransaction.json',
				params: {
					budgetAnalysisId: vm.get('budgetAnalysisId'),
					budgetAnalysisTransactionId: vm.get('budgetAnalysisTransactionId'),
					transactionId: vm.get('budgetAnalysisDialogTransactionId'),
					selectionType: vm.get('detailData.promoteActionVersionSelectionType.id')
				},
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					me.invalidateChart();
					me.reloadBudgetAnalysisGridStore();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();

		//me.onPromoteActionDialogClose();
		this.getView().getPromoteActionBrowseGridDialog().hide();
	},

	onPromoteActionDialogClose: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'budget/rollbackBudgetAnalysisAvailablePromoteActionSelectionTransaction.json',
				params: {
					budgetAnalysisId: vm.get('budgetAnalysisId'),
					budgetAnalysisTransactionId: vm.get('budgetAnalysisTransactionId'),
					transactionId: vm.get('budgetAnalysisDialogTransactionId')
				},
				tContext: vm.get('tContext')
			})
			.then(function (result) {
			})
			.always(v.setLoading.bind(v, false))
			.done();

		this.getView().getPromoteActionBrowseGridDialog().hide();
	},

	reloadBudgetAnalysisGridStore: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		const params = {
			budgetAnalysisId: vm.get('budgetAnalysisId'),
			carBrand: vm.get('detailData.carBrand.id'),
			validSince: vm.get('detailData.validSince'),
			validUntil: vm.get('detailData.validUntil'),
			selectionType: vm.get('detailData.promoteActionVersionSelectionType.id')
		};

		if (!(params.validSince && params.validUntil && params.carBrand && params.selectionType)) {
			return;
		}

		if (params.carBrand == null || params.validSince == null || params.validUntil == null || params.selectionType == null) {
			v.down('sdbpBudgetAnalysisGrid').getStore().removeAll();
		}

		this.ensureTransaction(function () {
			params.transactionId = vm.get('budgetAnalysisTransactionId');
			BC.utils.RequestUtils
				.ajax({
					url: 'budget/modifyBudgetAnalysisPromoteActionList.json',
					params: params,
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					if (result.success) {
						v.down('sdbpBudgetAnalysisGrid').getStore().loadRawData(result.data);
						//vm.set('detailData.promoteActionList', result.data);
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		});
	},

	onBudgetAnalysisGridCheckChange: function (cmp, rowIndex, checked, record) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		this.ensureTransaction(function () {
			BC.utils.RequestUtils
				.ajax({
					url: 'budget/modifyBudgetAnalysisPromoteActionSelection.json',
					params: {
						budgetAnalysisId: vm.get('budgetAnalysisId'),
						transactionId: vm.get('budgetAnalysisTransactionId'),
						promoteActionId: record.data.promoteActionId,
						validSince: vm.get('detailData.validSince'),
						validUntil: vm.get('detailData.validUntil'),
						selectionType: BC.utils.RecordUtils.idOf(vm.get('detailData.promoteActionVersionSelectionType')),
						isSelected: checked
					},
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					if (result.success) {
						me.invalidateChart();
						let store = v.down('sdbpBudgetAnalysisGrid').getStore(),
							rec = store.findRecord('promoteActionId', result.data.currentPromoteActionItem.promoteActionId),
							index = store.indexOf(rec);

						store.removeAt(index);
						store.insert(index, result.data.currentPromoteActionItem);
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		});
	},

	onBudgetAnalysisGridVersionSelect: function (cmp) {
		let rec = cmp.up().getWidgetRecord();

		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		this.ensureTransaction(function () {
			BC.utils.RequestUtils
				.ajax({
					url: 'budget/modifyBudgetAnalysisPromoteActionVersion.json',
					params: {
						budgetAnalysisId: vm.get('budgetAnalysisId'),
						transactionId: vm.get('budgetAnalysisTransactionId'),
						validSince: vm.get('detailData.validSince'),
						validUntil: vm.get('detailData.validUntil'),
						promoteActionVersionId: rec.data.promoteActionVersion
					},
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					if (result.success) {
						me.invalidateChart();
						let store = v.down('sdbpBudgetAnalysisGrid').getStore(),
							rec = store.findRecord('promoteActionId', result.data.currentPromoteActionItem.promoteActionId),
							index = store.indexOf(rec);

						store.removeAt(index);
						store.insert(index, result.data.currentPromoteActionItem);
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		});
	},

	onBtnCopy: function () {
		SDBP.MainTabPanel.copyBudgetAnalysisDetail(this.getViewModel().get('budgetAnalysisId'));
	},

	onCategoryRender: function (cmp, value) {
		var id = cmp.getChart().id + '-' + cmp.id,
			canvas = document.getElementById(id).querySelector('canvas'),
			record = this.getViewModel().getStore(cmp.getChart().name === "partChart" ? 'chartStore' : 'chartStore2').findRecord(
				SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel.metadata.label.name, value),
			data = record && record.getData();

		document.getElementById(id).style.cssText += ';z-index: 50 !important;';
		return {
			value: value,
			canvas: canvas,
			tooltip: data && data.tooltip
		}
	},

	onNumericRender: function (axis, label) {
		let format = this.getNumberFormatBasedOnKPI();
		return BC.utils.CommonUtils.numberFormat(label, format);
	},

	onBarRender: function (toolTip, record) {
		/** @type {SDBP.budget.analysis.BudgetAnalysisChartValueOTO} */
		const data = record.getData();

		let format = this.getNumberFormatBasedOnKPI();
		if (data.sourceValue != null || data.targetValue != null) {
			let valueA = Ext.isEmpty(data.sourceValue) ? '' : BC.utils.CommonUtils.numberFormat(data.sourceValue, format),
				valueB = Ext.isEmpty(data.targetValue) ? '' : BC.utils.CommonUtils.numberFormat(data.targetValue, format);
			toolTip.setHtml('A: ' + valueA + ' - B: ' + valueB);
		} else toolTip.setHtml(null);
	},

	onCarModelShowSearch: function (multiSelector) {
		const vm = this.getViewModel(),
			store = vm.getStore('carModelSearchStore');

		//if (vm.get('customerCategoryBehavior') === BC.utils.BehaviorUtils.behaviors.ENABLED) {

		multiSelector.onShowSearch.call(multiSelector);
		if (store) {
			//store.reload();
			this.loadCarModelSearchStore(multiSelector.searchPopup);
		}
		//}
	},

	loadCarModelSearchStore: function (searchPopup) {
		const me = this,
			vm = me.getViewModel(),
			carModelStore = vm.getStore('carModelStore'),
			carModelSearchStore = vm.getStore('carModelSearchStore'),
			params = vm.get('carModelStoreExtraParams');

		searchPopup.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'budget/getAvailableCarModelList2.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				let data = result.data,
					searchGrid = searchPopup.lookupReference('searchGrid');

				if (result.success && result.data) {
					carModelSearchStore.setRoot({ childrenList: data, expanded: true });
					searchGrid.expandAll();

					carModelStore.each(rec => {
						let searchRec = carModelSearchStore.getById(rec.data.id);
						if (searchRec) {
							searchPopup.items.getAt(0).getView().setChecked(searchRec, true);
						}
					});
				}
				searchPopup.setLoading(false);
			})
			.done();
	},

	onShowSearchCustomerCategory: function (multiSelector) {
		const vm = this.getViewModel(),
			store = vm.getStore('customerCategorySearchStore');

		if (vm.get('customerCategoryBehavior') === BC.utils.BehaviorUtils.behaviors.ENABLED) {

			multiSelector.onShowSearch.call(multiSelector);
			if (store) {
				this.loadCustomerCategorySearchStore(multiSelector.searchPopup);
			}
		}
	},

	loadCustomerCategorySearchStore: function (searchPopup) {
		const me = this,
			vm = me.getViewModel(),
			customerCategoryStore = vm.getStore('customerCategoryStore'),
			customerCategorySearchStore = vm.getStore('customerCategorySearchStore'),
			params = vm.get('customerCategoryStoreExtraParams');

		searchPopup.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'budget/getAvailableCustomerCategoryList.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				let data = result.data,
					searchGrid = searchPopup.lookupReference('searchGrid');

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
				searchPopup.setLoading(false);
			})
			.done();
	},

	/**
	 * @param {String} value
	 * @param {Object} metadata
	 * @param {SDBP.modelGen.budget.analysis.BudgetAnalysisPromoteActionItemOTOModel}record
	 */
	promoteActionNameRenderer: function (value, metadata, record) {
		let val = value;
		if (record.get(SDBP.modelGen.budget.analysis.BudgetAnalysisPromoteActionItemOTOModel.metadata.validPeriodWarning.name)) {
			val += ' <div class="valid-period-warning" style="height: 16px; width:16px;" data-qtip="' + SDBP.i18n.text.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTab.grid.row.VALID_PERIOD_WARNING + '"></div>';
		}
		return val;
	}

});
