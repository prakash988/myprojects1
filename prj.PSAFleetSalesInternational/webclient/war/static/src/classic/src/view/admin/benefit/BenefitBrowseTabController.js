/**
 * Benefit Browse Tab Controller
 *
 * @author Vivek.gn
 * @since 27-05-2021
 */
Ext.define('PSAFS.view.admin.benefit.BenefitBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsBenefitBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.benefit.BenefitBrowseViewOTOModel',
		'PSAFS.modelGen.admin.benefit.ChangedBenefitITOModel'
	],

	onRefresh: function () {
		if (this.getViewModel().getStore('gridStore')) {
			this.getViewModel().getStore('gridStore').reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.modelGen.admin.benefit.BenefitBrowseViewOTOModel} */
			d = data.data;
		vm.set('benefitCreationPermissionLevel', d.benefitCreationPermissionLevel);
		vm.set(
			PSAFS.modelGen.admin.benefit.BenefitBrowseViewOTOModel.metadata.benefitListExportPermissionLevel.name,
			d.benefitListExportPermissionLevel
		);
	},

	createNewBenefit: function () {
		const vm = this.getViewModel(),
			dlg = this.getView().getBenefitDetailDialog();

		dlg.getForm().reset();
		vm.set('benefitId', null);
		this.loadDetail(null, BC.utils.BehaviorUtils.modes.create);
	},

	loadDetail: function (benefitId, mode) {
		const me = this,
			vm = me.getViewModel(),
			url = mode === BC.utils.BehaviorUtils.modes.create ?
				'admin/readBenefitDetailForNew.json' : 'admin/readBenefitDetailData.json',
			modeLabel = mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL;
		let params = {};

		if (mode === BC.utils.BehaviorUtils.modes.view) {
			params = {
				benefitId: benefitId || vm.get('benefitDetailData.benefitId'),
			}
		}
		vm.set('benefitDetailDialogMode', mode);
		const dlg = me.getView().getBenefitDetailDialog();

		dlg.show();
		dlg.setTitle(PSAFS.i18n.text.admin.benefitDetailDialog.TITLE + " - " + modeLabel);
		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.modelGen.admin.benefit.BenefitDetailOTOModel}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('benefitDetailData', data);
					vm.set('benefitModificationPermissionLevel', data.benefitModificationPermissionLevel);
					vm.set('benefitDeletionPermissionLevel', data.benefitDeletionPermissionLevel);
					vm.set('marketFieldPermissionLevel', data.marketFieldPermissionLevel);
					vm.set('benefitId', data.benefitId);
					vm.set('changeTimestamp', data.changeTimestamp);
					vm.set('marketId', data.market.id);
					vm.notify();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onSave: function () {
		const me = this,
			vm = me.getViewModel(),
			view = this.getView(),
			dlg = view.getBenefitDetailDialog(),
			dlgMode = vm.get('benefitDetailDialogMode'),
			url = dlgMode === BC.utils.BehaviorUtils.modes.edit ? 'admin/updateBenefitData.json' : 'admin/createBenefit.json';
		let params = me.createChangedBenefitITO(dlgMode);

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					view.fireEvent('dataChanged');
					if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
						me.loadDetail(vm.get('benefitDetailData.benefitId'), BC.utils.BehaviorUtils.modes.view);
					} else {
						me.loadDetail(result.data.id, BC.utils.BehaviorUtils.modes.view);
					}
					me.onRefresh();
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	createChangedBenefitITO: function () {
		const me = this,
			vm = me.getViewModel(),
			benefitDetailData = vm.get('benefitDetailData');
		let ito;
		/**
		 * @returns {PSAFS.modelGen.admin.benefit.ChangedBenefitITOModel}
		 */
		ito = BC.utils.RecordUtils.getByTOMetadata(benefitDetailData, PSAFS.modelGen.admin.benefit.ChangedBenefitITOModel.metadata);
		ito.changeTimestamp = vm.get('changeTimestamp');

		ito.marketId = vm.get('marketId');

		return ito;
	},

	onBtnDetail: function () {
		const vm = this.getViewModel(),
			selection = this.getViewModel().get('selectedRecord').data;

		if (selection) {
			this.loadDetail(selection.benefitId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	onEdit: function () {
		const dlg = this.getView().getBenefitDetailDialog();

		this.getViewModel().set('benefitDetailDialogMode', BC.utils.BehaviorUtils.modes.edit);
		dlg.setTitle(PSAFS.i18n.text.admin.benefitDetailDialog.TITLE1 + " - " + BC.i18n.text.common.btn.edit.LABEL);
	},

	onCancel: function () {
		const me = this,
			vm = this.getViewModel(),
			dialogMode = vm.get('benefitDetailDialogMode');

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			me.onCloseDialog();
		} else {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.loadDetail(vm.get('benefitId'), BC.utils.BehaviorUtils.modes.view);
					}
				}
			);
		}
	},

	onCloseDialog: function () {
		this.getView().getBenefitDetailDialog().hide();
	},

	onDelete: function () {
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getBenefitDetailDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'admin/deleteBenefit.json',
						params: {
							benefitId: vm.get('benefitDetailData.benefitId'),
							changeTimestamp: vm.get('benefitDetailData.changeTimestamp'),
						}
					})
					.then(function (result) {
						if (result.success) {
							me.onCloseDialog();
							me.onRefresh();
						}
					}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		});
	},

	onMarketChange: function (cmp, newVal) {
		const vm = this.getViewModel();
		if (cmp.hasFocus === true) {
			vm.set('marketId', newVal);
		}
	}
});