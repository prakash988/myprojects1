/**
 * correction Planning Parameter Detail Dialog Controller
 *
 * @author jaroslav.rulisek
 * @since 29.07.2021
 */
Ext.define('SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdbpCorrectionPlanningParameterDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils'
	],

	uses: [
		'SDBP.EnumMetadata',
		'SDBP.modelGen.admin.planning.ChangedCorrectionPlanningParameterITOModel',
		'SDBP.modelGen.admin.planning.NewCorrectionPlanningParameterITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create ?
				'admin/planning/readCorrectionPlanningParameterDetailForNew.json' :
				'admin/planning/readCorrectionPlanningParameterDetail.json',
			params = { correctionPlanningParameterId: vm.get('correctionPlanningParameterId') };

		v.setLoading(true);

		if (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create) {   //it means copy
			vm.set('correctionPlanningParameterId', null);
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.admin.planning.CorrectionPlanningParameterDetailOTO} */
				const data = result.data;
				if (result.success && data) {
					data.validSince = Ext.Date.parse(data.validSince, BC.utils.DateUtils.formats.SERVER);
					data.validUntil = Ext.Date.parse(data.validUntil, BC.utils.DateUtils.formats.SERVER);

					vm.set('validSinceOrig', data.validSince);
					vm.set('validUntilOrig', data.validUntil);

					vm.set('detailData', data);
					vm.set('correctionPlanningParameterCreationPermissionLevel', data.correctionPlanningParameterCreationPermissionLevel);
					vm.set('correctionPlanningParameterDeletionPermissionLevel', data.correctionPlanningParameterDeletionPermissionLevel);
					vm.set('correctionPlanningParameterModificationPermissionLevel', data.correctionPlanningParameterModificationPermissionLevel);
					vm.getStore('customerCategoryStore').loadRawData(data.customerCategoryList);
					vm.getStore('prCodeListStore').loadRawData(data.prCodeList);
					vm.getStore('nadinActionListStore').loadRawData(data.nadinActionList);

					if (data.carModelCondition) {
						vm.getStore('includedCarModelPatternListStore').loadRawData(data.carModelCondition.includedCarModelPatternList);
						vm.getStore('excludedCarModelPatternListStore').loadRawData(data.carModelCondition.excludedCarModelPatternList);
					}

					vm.set('includedCarModelPatternSelection', null);
					vm.set('excludedCarModelPatternSelection', null);
				}
			})

			.always(v.setLoading.bind(v, false))
			.done();
	},

	onCloseDialog: function () {
		this.getView().destroy();
	},

	onEditCancel: function () {
		let me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.onRefresh();
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);

				}
			}
		);
	},

	onEdit: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onBtnCopy: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.create);
		this.getViewModel().set('detailData', null);
		this.onRefresh();
	},

	onSave: function () {
		const me = this,
			v = me.getView();

		if (!v.getForm().isValid()) {
			return;
		}

		const vm = me.getViewModel(),
			/** @type {SDBP.admin.planning.NewCorrectionPlanningParameterITO | SDBP.admin.planning.ChangedCorrectionPlanningParameterITO} */
			saveData = this.createSaveData(),
			params = BC.utils.RequestUtils.encodeRequestParams(saveData),
			url = vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create ?
				'admin/planning/createCorrectionPlanningParameter.json' :
				'admin/planning/modifyCorrectionPlanningParameter.json';

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
			})
			.then(function (result) {
				/** @type {SDBP.admin.planning.PlanningParameterOperationResultOTO} */
				const data = result.data;

				v.processResponse(data, function () {
					vm.set('correctionPlanningParameterId', data.planningParameterId);
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				});

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @returns {SDBP.admin.planning.NewCorrectionPlanningParameterITO | SDBP.admin.planning.ChangedCorrectionPlanningParameterITO} r
	 * */
	createSaveData: function () {
		const vm = this.getViewModel(),
			data = vm.get('detailData'),
			dialogMode = vm.get('dialogMode'),
			r = (dialogMode === BC.utils.BehaviorUtils.modes.edit)
				? BC.utils.RecordUtils.getByTOMetadata(data, SDBP.modelGen.admin.planning.ChangedCorrectionPlanningParameterITOModel.metadata)
				: BC.utils.RecordUtils.getByTOMetadata(data, SDBP.modelGen.admin.planning.NewCorrectionPlanningParameterITOModel.metadata);

		if (data.correctionInDays) {
			const multiplikator = vm.get('correctionInDaysMultiplikator');
			r.correctionInDays = data.correctionInDays * BC.utils.RecordUtils.idOf(multiplikator);
		}

		r.customerCategoryList = r.nadinActionList = r.prCodeList = [];


		switch (BC.utils.RecordUtils.idOf(data.parameterDiscriminator)) {
			case SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.constants.CUSTOMER_CATEGORY.name:
				r.customerCategoryList = BC.utils.RecordUtils.idsOf(this.getStore('customerCategoryStore').getRange());
				break;

			case SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.constants.NADIN_ACTION.name:
				const nadinActionList = this.getStore('nadinActionListStore').getRange();
				const nadinMapped = nadinActionList.map(x => {
					const isCustom = x.data && x.data.externalActionDefinitionCreated === false;
					let id = BC.utils.RecordUtils.idOf(x);
					if (Ext.isNumber(id)) {
						id = id < 0 ? -id : null;
					}
					return {
						externalNadinActionCode: isCustom ? x.data.text : null,
						externalNadinActionDefinitionId: isCustom ? null : id
					}
				});

				r.nadinActionList = nadinMapped;
				break;

			case SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.constants.PR_CODE.name:
				r.prCodeList = this.getStore('prCodeListStore').getRange().map(x => x.data.text);
				break;

			case SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.constants.CAR_MODEL.name:
				r.carModelCondition = {};
				r.carModelCondition.excludedCarModelPatternList = this.getStore('excludedCarModelPatternListStore').getRange().map(x => x.data.text);
				r.carModelCondition.includedCarModelPatternList = this.getStore('includedCarModelPatternListStore').getRange().map(x => x.data.text);
				break;
		}
		return r;
	},

	onDelete: function () {
		let me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			params = {
				correctionPlanningParameterId: vm.get('correctionPlanningParameterId'),
				changeTimestamp: vm.get('detailData').changeTimestamp
			};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'admin/planning/deleteCorrectionPlanningParameter.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {

						v.processResponse(result.data, function () {
							v.destroy();
						});
					})
					.always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onHistoryBtnClick: function () {
		this.getView().getCorrectionPlanningParameterHistoryDialog().show();
	},

	onCloseHistoryDialog: function () {
		this.getView().getCorrectionPlanningParameterHistoryDialog().hide();
	},

	reloadCorrectionPlanningHistoryGrid: function () {
		this.getViewModel().getStore('correctionPlanningHistoryGridStore').load();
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
				planningParameterId: vm.get('detailData.correctionPlanningParameterId'),
				planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.CORRECTION
			};

		searchPopup.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/planning/getAvailableCustomerCategoryList.json',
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

	/**
	 * @param {String} searchFieldValue
	 * @param {Object} newItem
	 * @param {SDBP.component.multiselector.MultiSelectorSearch.ListMultiSelectorSearchWithAdd} component
	 */
	onNewItem: function (searchFieldValue, newItem, component) {
		newItem.externalActionDefinitionCreated = false;
	},
	/**
	 * Handle adding pattern based on btn id
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onPatternAdd: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			modelCodeMask = vm.get('modelCodeMask') || '******',
			modelExtensionCodeMask = vm.get('modelExtensionCodeMask') || '***',
			data = {},
			store = (component.initialConfig.id === 'btnIncludePatternAdd')
				? vm.getStore('includedCarModelPatternListStore')
				: vm.getStore('excludedCarModelPatternListStore'),
			record = store.getModel().create();

		data.text = `${modelCodeMask.toUpperCase()}/${modelExtensionCodeMask.toUpperCase()}`;

		record.set(data);
		store.add(record);

		component.initialConfig.id === 'btnIncludePatternAdd'
			? vm.set('includedCarModelPatternSelection', record)
			: vm.set('excludedCarModelPatternSelection', record);

		vm.set('modelCodeMask', null);
		vm.set('modelExtensionCodeMask', null);
	},

	/**
	 * Handle removing pattern based on btn id
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onPatternRemove: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			store = (component.initialConfig.id === 'btnIncludePatternRemove')
				? vm.getStore('includedCarModelPatternListStore')
				: vm.getStore('excludedCarModelPatternListStore'),
			selection = (component.initialConfig.id === 'btnIncludePatternRemove')
				? vm.get('includedCarModelPatternSelection')
				: vm.get('excludedCarModelPatternSelection');

		store.remove(selection);
	},
});