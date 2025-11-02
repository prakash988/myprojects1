/**
 * Stock Planning Detail Dialog Controller
 *
 * @author petr.darbujan
 * @since 14.10.2021
 */
Ext.define('SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdbpStockPlanningDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'SDBP.modelGen.admin.planning.ChangedStockPlanningParameterITOModel',
		'SDBP.modelGen.admin.planning.NewStockPlanningParameterITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create ?
				'admin/planning/readStockPlanningParameterDetailForNew.json' :
				'admin/planning/readStockPlanningParameterDetail.json',
			params = { stockPlanningParameterId: vm.get('stockPlanningParameterId') };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.admin.planning.StockPlanningParameterDetailOTO} */
				const data = result.data;
				if (result.success && data) {
					data.validSince = Ext.Date.parse(data.validSince, BC.utils.DateUtils.formats.SERVER);
					data.validUntil = Ext.Date.parse(data.validUntil, BC.utils.DateUtils.formats.SERVER);
					vm.set('validSinceOrig', data.validSince);
					vm.set('validUntilOrig', data.validUntil);

					vm.set('dialogDetailRecord', data);
					vm.getStore('customerCategoryStore').loadRawData(data.customerCategoryList);
					vm.getStore('carListStore').loadRawData(data.carModelList);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onDialogClose: function () {
		this.getView().destroy();
	},

	onDialogCancel: function () {
		let me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}
		);
	},

	onDialogEdit: function () {
		let me = this,
			vm = me.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onBtnCopy: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.create);
		this.onRefresh();
	},


	onStockDialogDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let params = {};

		params.stockPlanningParameterId = vm.get('dialogDetailRecord.stockPlanningParameterId');
		params.changeTimestamp = vm.get('dialogDetailRecord.changeTimestamp');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				v.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'admin/planning/deleteBudgetAnalysis.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext')
					})
					.then(function (result) {
						v.processResponse(result.data, function () {
							v.destroy();
						});

					}).always(v.setLoading.bind(v, false))
					.done();
			} else {
				v.setLoading(false);
			}
		});
	},

	onDialogSave: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dialogMode = vm.get('dialogMode'),
			detailData = vm.get('dialogDetailRecord');

		if (!v.getForm().isValid()) {
			return;
		}

		if (!this.isCustomerCategoryValid()) {
			return;
		}

		let url = 'admin/planning/modifyStockPlanningParameter.json',
			params = {};

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			params = BC.utils.RecordUtils.getByTOMetadata(
				detailData,
				SDBP.modelGen.admin.planning.NewStockPlanningParameterITOModel.metadata);
			url = 'admin/planning/createStockPlanningParameter.json';
		} else {
			params = BC.utils.RecordUtils.getByTOMetadata(
				detailData,
				SDBP.modelGen.admin.planning.ChangedStockPlanningParameterITOModel.metadata);
		}

		let store = vm.getStore('customerCategoryStore'),
			arr = [];

		store.each(function (rec) {
			arr.push(rec.data)
		});

		params.customerCategoryList = BC.utils.RecordUtils.idsOf(arr);

		params.carModelList = BC.utils.RecordUtils.idsOf(this.getStore('carListStore').getRange());

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type{SDBP.admin.planning.PlanningParameterOperationResultOTO} */
				const data = result.data;

				v.processResponse(data, function () {
					vm.set('stockPlanningParameterId', data.planningParameterId);
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				});

			}).always(v.setLoading.bind(v, false))
			.done();
	},


	/**
	 * @returns {boolean}
	 * @private
	 */
	isCustomerCategoryValid: function () {
		/** @type {SDBP.admin.planning.StockPlanningParameterDetailOTO} */
		const data = this.getViewModel().get('dialogDetailRecord');

		if (Ext.isEmpty(data.fieldDescriptorList)) {
			return true;
		}
		let isValid = true;
		for (let i = 0; i < data.fieldDescriptorList.length; i++) {
			if (data.fieldDescriptorList[i].fieldName === 'customerCategoryList' && data.fieldDescriptorList[i].mandatory) {
				if (this.getStore('customerCategoryStore').getCount() === 0) {
					isValid = false;
					BC.utils.MessageUtils.showWarning(SDBP.i18n.text.view.admin.parameter.stock.detail.StockPlanningDetailDialog.msg.CUSTOMER_CATEGORY_IS_MANDATORY,);
				}
				break;
			}
		}
		return isValid;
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
			customerCategorySearchStore = vm.getStore('customerCategorySearchStore');

		searchPopup.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/planning/getAvailableCustomerCategoryList.json',
				tContext: vm.get('tContext'),
				params: {
					planningParameterId: vm.get('dialogDetailRecord.stockPlanningParameterId'),
					planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.STOCK
				}
			})
			.then(function (result) {
				let data = result.data,
					searchGrid = me.getView().lookupReference('stockCustomerCategoryMultiSelector').down('[reference=searchGrid]');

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

	onStockHistory: function () {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			stockHistoryGridStore = vm.getStore('stockModelHistoryGridStore');

		v.getStockHistoryDialog().show();

		stockHistoryGridStore.reload();
	},

	onStockHistoryDialogClose: function () {
		this.getView().getStockHistoryDialog().hide();
	},
});