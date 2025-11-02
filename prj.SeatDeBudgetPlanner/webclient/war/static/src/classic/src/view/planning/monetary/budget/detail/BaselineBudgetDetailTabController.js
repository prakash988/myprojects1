/**
 * BaselineBudget Detail Tab Controller
 *
 * @author rulda
 * @since 19/2/2020
 */
Ext.define('SDBP.view.planning.monetary.budget.detail.BaselineBudgetDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpBaselineBudgetDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils'
	],

	uses: [
		'SDBP.component.main.MainTabPanel',
		'SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel',
		'SDBP.modelGen.budget.baseline.ChangedBaselineBudgetITOModel',
		'SDBP.modelGen.budget.baseline.CopiedBaselineBudgetITOModel',
		'SDBP.modelGen.budget.baseline.NewBaselineBudgetITOModel'
	],

	onRender: function () {
//		this.getView().setLoading(true);
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		this.readDetailData();
	},

	readDetailData: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			isCreate = vm.isCreateMode(),
			isCopy = vm.get('isCopy'),
			baselineBudgetId = vm.get('baselineBudgetId'),
			forNew = (isCreate || isCopy != null),
			url = forNew
				? 'budget/readBaselineBudgetDetailForNew.json'
				: 'budget/readBaselineBudgetDetail.json',
			params = forNew
				? { baselineBudgetId: baselineBudgetId, isCopy: isCopy }
				: { baselineBudgetId: baselineBudgetId };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.budget.baseline.BaselineBudgetDetailOTO} */
				const data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('baselineBudgetRecord', data);

						const accordionData = data.baselineBudgetPlanData == null
							? null
							: data.baselineBudgetPlanData.customerCategoryItemList;

						vm.set('baselineBudgetPlanData', accordionData);
						//me.prepareAccordion(accordionData);

						vm.notify();
						v.refreshMode();
					});
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/** @private
	 * @returns {SDBP.budget.baseline.CopiedBaselineBudgetITO} */
	getCopiedBaselineBudgetITO: function () {
		const vm = this.getViewModel(),
			baselineBudgetId = vm.get('baselineBudgetId'),
			record = vm.get('baselineBudgetRecord');

		const result = BC.utils.RecordUtils.getByTOMetadata(record, SDBP.modelGen.budget.baseline.CopiedBaselineBudgetITOModel.metadata);
		result.sourceBaselineBudgetId = baselineBudgetId;
		return result;
	},

	onSave: function () {
		const v = this.getView();
		if (v.down('bcFormPanel').isValid()) {
			const me = this,
				vm = me.getViewModel(),
				isCreate = vm.isCreateMode(),
				baselineBudgetId = vm.get('baselineBudgetId'),

				/** @type  {SDBP.budget.baseline.BaselineBudgetDetailOTO } */
				record = vm.get('baselineBudgetRecord'),

				url = isCreate
					? (baselineBudgetId === null)
						? 'budget/createBaselineBudget.json'
						: 'budget/copyBaselineBudget.json'
					: 'budget/modifyBaselineBudget.json',

				/** @type { SDBP.budget.baseline.NewBaselineBudgetITO | SDBP.budget.baseline.ChangedBaselineBudgetITO | SDBP.budget.baseline.CopiedBaselineBudgetITO} */
				params = isCreate
					? (baselineBudgetId === null)
						? BC.utils.RecordUtils.getByTOMetadata(record, SDBP.modelGen.budget.baseline.NewBaselineBudgetITOModel.metadata)
						: this.getCopiedBaselineBudgetITO()
					: BC.utils.RecordUtils.getByTOMetadata(record, SDBP.modelGen.budget.baseline.ChangedBaselineBudgetITOModel.metadata);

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
							vm.set("baselineBudgetId", result.data.id);
							vm.set('isCopy', null);
						}

						me.fireDataChangedEvent(vm.get('baselineBudgetId'), isCreate ? BC.utils.RecordUtils.recordState.INSERTED : BC.utils.RecordUtils.recordState.UPDATED);

						vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onEditCancel: function () {
		const me = this;
		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				const vm = me.getViewModel();

				if (vm.isCreateMode()) {
					me.onClose();
				} else {
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}
		});
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			params = {
				baselineBudgetId: vm.get('baselineBudgetRecord.baselineBudgetId'),
				changeTimestamp: vm.get('baselineBudgetRecord.changeTimestamp')
			};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'budget/deleteBaselineBudget.json',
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
			}
		});
	},

	onEdit: function () {
		const vm = this.getViewModel();
		vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	fireDataChangedEvent: function (id, state) {
		const v = this.getView();
		if (v.hasListener('datachanged')) {
			const dataChangedArgs = {
				idName: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetId.name,
				idValue: id,
				recordState: state
			};
			v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
		}
	},

	onBaselineBudgetPlanTemplateExport: function () {
		const vm = this.getViewModel(),
			params = { baselineBudgetId: vm.get('baselineBudgetId') };

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'budget/getBaselineBudgetPlanTemplateAsyncProcess.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				}
			},
			true
		);
	},

	downloadDocument: function (value) {
		BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia",
			{ "docId": value.id },
			true,
			null
		);
	},

	onNewVersion: function () {
		const vm = this.getViewModel();
		SDBP.MainTabPanel.openBaselineBudgetDetail(vm.get('baselineBudgetId'), false);
	},

	onCopyVersion: function () {
		const vm = this.getViewModel();
		SDBP.MainTabPanel.openBaselineBudgetDetail(vm.get('baselineBudgetId'), true);
	},

	createdTextRenderer: function (value){
		const vm = this.getViewModel(),
			createdAt = vm.get('baselineBudgetRecord.createdAt');
		if (value != null && createdAt != null) {
			return value + ' am: ' + BC.utils.DateUtils.formatDate(createdAt);
		}
		return '';
	},

	changeTextRenderer: function (value){
		const vm = this.getViewModel(),
			changedAt = vm.get('baselineBudgetRecord.changedAt');
		if (value != null && changedAt != null) {
			return value + ' am: ' + BC.utils.DateUtils.formatDate(changedAt);
		}
		return '';
	}
});