/**
 * Promote Action Analysis BrowseTab Controller
 *
 * @author petr.darbujan
 * @since 28.03.2023
 */
Ext.define('SDBP.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionAnalysisBrowseTabController',

	requires: [
		'BC.component.form.ComboBox',
		'BC.store.KeyValueStore',
		'SDBP.i18n',
		'Ext.util.Format',
		'SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel'
	],

	uses: [
		'BC.component.form.KeyValueCombo',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n'
	],

	/**
	 * @param {Ext.Component} component
	 */
	onRender: function (component) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		let params = {
			promoteActionAnalysisType: vm.get('promoteActionAnalysisType'),
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'promoteActionAnalysis/readPromoteActionAnalysisFilter.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.planning.monetary.action.analysis.PromoteActionAnalysisFilterOTO} data */
				const data = result.data;

				if (result.success && data) {
					if (me.isOverallOverview(vm)) {
						me.generateBaselineBudgetList(data.baselineBudgetList);
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onRefresh: function () {
		const v = this.getView(),
			vm = this.getViewModel();


		let gridStore = vm.getStore('gridStore');
		if (!gridStore) {
			vm.notify();
			gridStore = vm.getStore('gridStore');
		}
		if (v.down('form').isValid()) {
			if (!vm.get('year')) {
				BC.utils.MessageUtils.showWarning(SDBP.i18n.text.iew.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.validation.MSG_YEAR);
				return;
			}
			gridStore.reload();
		}
	},

	/**
	 * Returns true when the promoteActionAnalysisType is OVERALL_OVERVIEW
	 * @param vm
	 * @return {boolean}
	 */
	isOverallOverview: function (vm) {
		return (vm.get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.OVERALL_OVERVIEW.name);
	},


	/**
	 * @private
	 */
	onGridStoreResponseData: function (store, responseData) {
		this.getViewModel().set('promoteActionAnalysisReportGenerationPermissionLevel', responseData.promoteActionAnalysisReportGenerationPermissionLevel);
		delete responseData.data.totalItem.itemId;
	},

	/**
	 * @private
	 * @param {Ext.data.Store} store
	 * @param {Ext.data.operation.Operation} operation
	 */
	onGridStoreBeforeLoad: function (store, operation) {
		const extraParams = operation.getProxy().extraParams;
		Ext.apply(extraParams, this.createPromoteActionAnalysisFilterITO());
	},


	/**
	 * @return {SDBP.planning.monetary.action.analysis.PromoteActionAnalysisFilterBaselineBudgetITO[] | null}
	 */
	createBaselineBudgetITOList: function (vm) {
		//const vm = this.getViewModel();
		let r = null;
		if (this.isOverallOverview(vm)) {
			this.getView().query('bcComboBox[name=baselineBudget]').forEach((combobox) => {
				if (combobox.getValue()) {
					if (r === null) {
						r = [];
					}
					r.push({
						baselineBudgetId: combobox.getValue(),
						carBrand: combobox.getStore().getProxy().extraParams['carBrand']
					});
				}
			});
		}

		return (Ext.isArray(r)) ? Ext.JSON.encode(r) : null;
	},

	/**
	 *
	 * @param {SDBP.planning.monetary.action.analysis.PromoteActionAnalysisFilterBaselineBudgetOTO[]} baselineBudgetList
	 */
	generateBaselineBudgetList: function (baselineBudgetList) {
		const me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			baselineBudgetListContainer = v.lookupReference('baselineBudgetListContainer');

		//It enlarges the height of the filter and multiSelectors when there shold be shown two baselineBudget components
		if (this.isOverallOverview(vm) && baselineBudgetList.length === 2) {
			let heightDiff = 50;
			const form = this.getView().down('form');
			form.setHeight(form.getHeight() + heightDiff);
			heightDiff = 26;
			this.getView().query('bcMultiSelectorField').forEach((item) => {
				item.multiSelector.setHeight(item.getHeight() + heightDiff);
			});
		}

		baselineBudgetListContainer.removeAll();
		let newList = [];
		const onBaselineBudgetStoreBeforeLoad = function (store, operation) {
			const extraParams = operation.getProxy().extraParams;
			extraParams['year'] = vm.get('year');
		};

		/** @type {SDBP.planning.monetary.action.analysis.PromoteActionAnalysisFilterBaselineBudgetOTO} item */
		baselineBudgetList.forEach((item) => {
			let newComboBox = {
				xtype: 'bcKeyValueCombo',
				fieldLabel: SDBP.i18n.text.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.baselineBudgetListContainerField.LABEL + ' ' + item.carBrand.text,
				name: 'baselineBudget',
				value: item.baselineBudget,
				queryCaching: false,
				allowBlank: false,
				bind: {
					behavior: '{overallFieldWhereYearIsRequiredBehavior}',
				},
				store: {
					type: 'bcKeyValueStore',
					tContext: vm.get('tContext'),
					addEmptyValue: true,
					url: 'promoteActionAnalysis/readAvailableBaselineBudgetList.json',
					proxy: {
						extraParams: {
							year: null,
							carBrand: item.carBrand.id
						}
					},
					listeners: {
						beforeload: onBaselineBudgetStoreBeforeLoad
					},
				}
			};
			newList.push(newComboBox)
		});
		baselineBudgetListContainer.add(newList);
	},

	createPromoteActionAnalysisFilterITO: function () {
		const vm = this.getViewModel();
		/** @type {SDBP.planning.monetary.action.analysis.PromoteActionAnalysisFilterITO} r */
		const r = {
			planningSheetAId: BC.utils.RecordUtils.idOf(vm.get('planningSheetA')),
			planningSheetBId: BC.utils.RecordUtils.idOf(vm.get('planningSheetB')),
			baselineBudgetList: this.createBaselineBudgetITOList(vm),
			promoteActionAnalysisType: vm.get('promoteActionAnalysisType'),
			carModelIdList: BC.utils.RecordUtils.idsOf(vm.get('carModelIdList')),
			customerCategoryIdList: BC.utils.RecordUtils.idsOf(vm.get('customerCategoryIdList')),
			dataSourceTypeList: BC.utils.RecordUtils.idsOf(vm.get('dataSourceTypeList')),
			promoteActionIdList: BC.utils.RecordUtils.idsOf(vm.get('promoteActionIdList')),
			promoteActionTypeGroupIdList: BC.utils.RecordUtils.idsOf(vm.get('promoteActionTypeGroupIdList')),
			selectedItemIdList: BC.utils.RecordUtils.idsOf(BC.utils.RecordUtils.idsOf(this.getViewModel().get('selectedRecord'))),
			showOnlySelectedItems: vm.get('showOnlySelectedItems'),
			validSince: vm.get('validSince'),
			validUntil: vm.get('validUntil')
		};

		r['selectedItemIdList'] = BC.utils.RecordUtils.idsOf(this.getViewModel().get('selectedRecord'));

		for (const paramName in r) {
			if (r[paramName] && paramName.endsWith('List')) {
				if (Ext.isArray(r[paramName]) && r[paramName].length === 0) {
					r[paramName] = null;
				}
			}
		}

		return r;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onExport: function (component, e) {
		const v = this.getView(),
			vm = this.getViewModel(),
			params = this.createPromoteActionAnalysisFilterITO();

		v.setLoading(true);
		BC.utils.ResourceUtils.generateAndDownloadFile({
				requestConfig: {
					url: 'promoteActionAnalysis/readPromoteActionAnalysisReportAsyncProcess.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				},
				finishCallbackFn: function () {
					v.setLoading(false);
				}
			},
			true);
	},

	/**
	 * @param {number} value
	 * @return {string|number}
	 */
	numberRenderer: function (value) {
		if (!Ext.isEmpty(value)) {
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER);
		}
		return '';
	},

	/**
	 * @param {number} value
	 * @return {string|number}
	 */
	euroRenderer: function (value) {
		return Ext.isNumber(value) ? this.numberRenderer(value) + ' €' : '';
	},

	/**
	 * @param {number} value
	 * @return {string|number}
	 */
	deltaUnitRenderer: function (value) {
		if (Ext.isNumber(value)) {
			if (value > 0) {
				return '<span style="color:red"> +' + this.numberRenderer(value) + '</span>';
			}
			return this.numberRenderer(value);
		}
		return '';
	},

	/**
	 * @param {number} value
	 * @return {string|number}
	 */
	deltaEuroRenderer: function (value) {
		return Ext.isNumber(value) ? this.deltaUnitRenderer(value) + ' €' : '';
	},

	/**
	 * Resets the promoteActionIdList to null when the validSince or validUntil have been changed
	 * @param {Ext.form.field.Date} field
	 * @param {Object} value
	 */
	onValidMothSelect: function (field, value) {
		const vm = this.getViewModel(),
			m = SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata,
			secondMonthValue = (field.getName() === m.validSince.name)
				? vm.get(m.validUntil.name)
				: vm.get(m.validSince.name);

		if (value && secondMonthValue) {
			vm.set(m.promoteActionIdList.name, null);
			this.getStore('availablePromoteActionsStore').reset();
		}
	},

	/**
	 * Resets the promoteActionIdList to null when the customer category have been changed
	 * @param {Ext.form.field.Date} field
	 * @param {Object} value
	 */
	onValidCustomerCategorySelect: function (field, value) {
		const vm = this.getViewModel(),
			m = SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata
		vm.set(m.promoteActionIdList.name, null);
		this.getStore('availablePromoteActionsStore').reset();
	},

	/**
	 * @param {Ext.data.Store} store
	 * @param {Ext.data.operation.Operation} operation
	 */
	onAvailablePlanningSheetsAStoreBeforeLoad: function (store, operation) {
		const extraParams = operation.getProxy().extraParams;
		Ext.apply(extraParams, { dataSourceTypes: BC.utils.RecordUtils.idsOf(this.getViewModel().get('dataSourceTypeList')) });
		if (Ext.isEmpty(extraParams.dataSourceTypes)) {
			extraParams.dataSourceTypes = null;
		}
	},

	/**
	 * @param {Ext.data.Store} store
	 * @param {Ext.data.operation.Operation} operation
	 */
	onAvailablePlanningSheetsBStoreBeforeLoad: function (store, operation) {
		const extraParams = operation.getProxy().extraParams;
		extraParams.dataSourceTypes = BC.utils.RecordUtils.idsOf(this.getViewModel().get('planningSheetA').get('dataSourceType'));
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onDataSourceTypeListChange: function (component, newValue, oldValue) {
		const vm = this.getViewModel();
		if (newValue) {
			const planningSheetA = vm.get('planningSheetA');
			let planningSheetA_dataSourceType = null;

			if (planningSheetA && planningSheetA.getId())
				planningSheetA_dataSourceType = BC.utils.RecordUtils.idOf(planningSheetA.get('dataSourceType'));

			if (planningSheetA_dataSourceType) {
				let dataSourceTypeMatch = false;
				for (let i = 0; i < newValue.length; i++) {
					if (planningSheetA_dataSourceType === newValue[i].getId()) {
						dataSourceTypeMatch = true;
					}
				}
				if (!dataSourceTypeMatch) {
					vm.set('planningSheetA', null);
					vm.set('planningSheetB', null);
				}
			}
		} else {
			vm.set('planningSheetA', null);
			vm.set('planningSheetB', null);
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onPlanningSheetASelect: function (combo, record) {
		if (Ext.isEmpty(record)) {
			this.getViewModel().set('planningSheetB', null);
			return;
		}
		const planningSheetB_dataSourceType = BC.utils.RecordUtils.idOf(this.getViewModel().get('planningSheetB.dataSourceType'));
		if (planningSheetB_dataSourceType !== BC.utils.RecordUtils.idOf(record.get('dataSourceType'))) {
			this.getViewModel().set('planningSheetB', null);
		}
	}

});