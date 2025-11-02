/**
 * Bonus Detail Exclusions Sub Tab Controller
 *
 * @author jakub.moravec
 * @since 24-09-2020
 */
Ext.define('PSAFS.view.bonus.detail.exclusions.BonusExclusionsSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsBonusExclusionsSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.bonus.exclusions.BonusExclusionConditionItemITOModel',
		'PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionITOModel',
		'PSAFS.modelGen.bonus.exclusions.CarUtilizationExclusionConditionITOModel',
		'PSAFS.modelGen.bonus.exclusions.ChangedBonusExclusionsDataITOModel',
		'PSAFS.view.bonus.detail.BonusMessageUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);
		let params = { bonusId: vm.get('bonusId') };

		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/readBonusExclusionsData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.bonus.exclusions.BonusExclusionsDataOTO} */
				const data = result.data;

				if (result.success === true && data) {
					Ext.suspendLayouts();

					if (vm.get('activateEditModeOnFirstRefresh')){
						vm.set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
						vm.set('activateEditModeOnFirstRefresh', false);
					}else{
						let bonusExclusionConditions = v.query('psafsBonusExclusionCondition');
						bonusExclusionConditions.forEach((bonusExclusionCondition) => {
							if(typeof bonusExclusionCondition.onGridChange === 'function'){
								bonusExclusionCondition.onGridChange();
							}
						});
					}

					vm.set('bonusExclusionsData', data);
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
		if (!this.getView().down('form').isValid()) {
			return;
		}
		const bonusExclusionConditions = this.getView().query('psafsBonusExclusionCondition');

		for (let i = 0; i < bonusExclusionConditions.length; i++) {
			if (bonusExclusionConditions[i].exclusionConditionType !== PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.UTILIZATION.name) {
				if (!(bonusExclusionConditions[0].isValid())) {
					return;
				}
			}
		}

		const params = this.createChangedExclusionsDataITO();

		this.doSave(params);
	},

	/**
	 * @param {PSAFS.bonus.exclusions.ChangedBonusExclusionsDataITO} params
	 */
	doSave: function (params) {
		const me = this,
			v = me.getView();

		const vm = me.getViewModel(),
			url = 'bonus/updateBonusExclusionsData.json';

		v.setLoading(true);

		params = BC.utils.RequestUtils.encodeRequestParams(params);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
			})
			.then(function (result) {
				if (result.success) {
					const data = result.data;
					PSAFS.view.bonus.detail.BonusMessageUtils.showInvalidatedProfitabilityStudyDialog(data.invalidatedProfitabilityStudyList);
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
					v.fireEvent('datachanged', v);
					v.fireEvent('save');
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},


	createBonusExclusionConditionItemITOListFromStore: function (store) {
		let itemList = [];
		store.getData().items.forEach((item) => {
			let newItem = BC.utils.RecordUtils.getByTOMetadata(item, PSAFS.modelGen.bonus.exclusions.BonusExclusionConditionItemITOModel.metadata);
			newItem.itemId = item.getId();
			itemList.push(newItem);
		})
		return itemList;
	},

	/**
	 * @returns {PSAFS.bonus.exclusions.ChangedBonusExclusionsDataITO}
	 */
	createChangedExclusionsDataITO: function () {
		const vm = this.getViewModel(),
			me = this,
			view = this.getView(),
			/** @type PSAFS.bonus.exclusions.BonusExclusionsDataOTO */
			bonusExclusionsData = this.getViewModel().get('bonusExclusionsData'),
			/** @type PSAFS.bonus.exclusions.ChangedBonusExclusionsDataITO */
			r = BC.utils.RecordUtils.getByTOMetadata(bonusExclusionsData, PSAFS.modelGen.bonus.exclusions.ChangedBonusExclusionsDataITOModel.metadata);


		/** @type PSAFS.component.bonus.detail.exclusions.BonusExclusionCondition[] */
		let bonusExclusionConditions = view.query('psafsBonusExclusionCondition'),
			exclusionConditionType = null;

		for (let i = 0; i < bonusExclusionConditions.length; i++) {
			// store = fieldSets[i].down('bcGridPanel').getStore();
			exclusionConditionType = bonusExclusionConditions[i].exclusionConditionType;

			switch (exclusionConditionType) {
				case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER_SUBSIDIARY.name:
					r.customerSubsidiaryExclusionCondition = BC.utils.RecordUtils.getByTOMetadata(bonusExclusionsData.customerSubsidiaryExclusionCondition, PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionITOModel.metadata);
					if (bonusExclusionConditions[i].hasSubmitValues) {
						r.customerSubsidiaryExclusionCondition.validSince = r.customerSubsidiaryExclusionCondition.validSince ? (Ext.isDate(r.customerSubsidiaryExclusionCondition.validSince) ? Ext.Date.format(r.customerSubsidiaryExclusionCondition.validSince, BC.utils.DateUtils.formats.SERVER) : r.customerSubsidiaryExclusionCondition.validSince) : null;
						r.customerSubsidiaryExclusionCondition.validUntil = r.customerSubsidiaryExclusionCondition.validUntil ? (Ext.isDate(r.customerSubsidiaryExclusionCondition.validUntil) ? Ext.Date.format(r.customerSubsidiaryExclusionCondition.validUntil, BC.utils.DateUtils.formats.SERVER) : r.customerSubsidiaryExclusionCondition.validUntil) : null;
						r.customerSubsidiaryExclusionCondition.itemList = me.createBonusExclusionConditionItemITOListFromStore(bonusExclusionConditions[i].down('grid').getStore());
					} else {
						r.customerSubsidiaryExclusionCondition = null;
					}
					break;
				case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CAR_MODEL.name:
					r.carModelExclusionCondition = BC.utils.RecordUtils.getByTOMetadata(bonusExclusionsData.carModelExclusionCondition, PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionITOModel.metadata);
					if (bonusExclusionConditions[i].hasSubmitValues) {
						r.carModelExclusionCondition.validSince = r.carModelExclusionCondition.validSince ? (Ext.isDate(r.carModelExclusionCondition.validSince) ? Ext.Date.format(r.carModelExclusionCondition.validSince, BC.utils.DateUtils.formats.SERVER) : r.carModelExclusionCondition.validSince) : null;
						r.carModelExclusionCondition.validUntil = r.carModelExclusionCondition.validUntil ? (Ext.isDate(r.carModelExclusionCondition.validUntil) ? Ext.Date.format(r.carModelExclusionCondition.validUntil, BC.utils.DateUtils.formats.SERVER) : r.carModelExclusionCondition.validUntil) : null;
						r.carModelExclusionCondition.itemList = me.createBonusExclusionConditionItemITOListFromStore(bonusExclusionConditions[i].down('grid').getStore());
					} else {
						r.carModelExclusionCondition = null;
					}
					break;
				case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.LEASER.name:
					r.leaserExclusionCondition = BC.utils.RecordUtils.getByTOMetadata(bonusExclusionsData.leaserExclusionCondition, PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionITOModel.metadata);
					if (bonusExclusionConditions[i].hasSubmitValues) {
						r.leaserExclusionCondition.validSince = r.leaserExclusionCondition.validSince ? (Ext.isDate(r.leaserExclusionCondition.validSince) ? Ext.Date.format(r.leaserExclusionCondition.validSince, BC.utils.DateUtils.formats.SERVER) : r.leaserExclusionCondition.validSince) : null;
						r.leaserExclusionCondition.validUntil = r.leaserExclusionCondition.validUntil ? (Ext.isDate(r.leaserExclusionCondition.validUntil) ? Ext.Date.format(r.leaserExclusionCondition.validUntil, BC.utils.DateUtils.formats.SERVER) : r.leaserExclusionCondition.validUntil) : null;
						r.leaserExclusionCondition.itemList = me.createBonusExclusionConditionItemITOListFromStore(bonusExclusionConditions[i].down('grid').getStore());
					} else {
						r.leaserExclusionCondition = null;
					}
					break;
				case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.UTILIZATION.name:
					r.carUtilizationExclusionCondition = BC.utils.RecordUtils.getByTOMetadata(bonusExclusionsData.carUtilizationExclusionCondition, PSAFS.modelGen.bonus.exclusions.CarUtilizationExclusionConditionITOModel.metadata);
					if (bonusExclusionConditions[i].hasSubmitValues) {
						r.carUtilizationExclusionCondition.validSince = r.carUtilizationExclusionCondition.validSince ? (Ext.isDate(r.carUtilizationExclusionCondition.validSince) ? Ext.Date.format(r.carUtilizationExclusionCondition.validSince, BC.utils.DateUtils.formats.SERVER) : r.carUtilizationExclusionCondition.validSince) : null;
						r.carUtilizationExclusionCondition.validUntil = r.carUtilizationExclusionCondition.validUntil ? (Ext.isDate(r.carUtilizationExclusionCondition.validUntil) ? Ext.Date.format(r.carUtilizationExclusionCondition.validUntil, BC.utils.DateUtils.formats.SERVER) : r.carUtilizationExclusionCondition.validUntil) : null;
					} else {
						r.carUtilizationExclusionCondition = null;
					}
					break;
				case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER.name:
					r.customerExclusionCondition = BC.utils.RecordUtils.getByTOMetadata(bonusExclusionsData.customerExclusionCondition, PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionITOModel.metadata);
					if (bonusExclusionConditions[i].hasSubmitValues) {
						r.customerExclusionCondition.validSince = r.customerExclusionCondition.validSince ? (Ext.isDate(r.customerExclusionCondition.validSince) ? Ext.Date.format(r.customerExclusionCondition.validSince, BC.utils.DateUtils.formats.SERVER) : r.customerExclusionCondition.validSince) : null;
						r.customerExclusionCondition.validUntil = r.customerExclusionCondition.validUntil ? (Ext.isDate(r.customerExclusionCondition.validUntil) ? Ext.Date.format(r.customerExclusionCondition.validUntil, BC.utils.DateUtils.formats.SERVER) : r.customerExclusionCondition.validUntil) : null;
						r.customerExclusionCondition.itemList = me.createBonusExclusionConditionItemITOListFromStore(bonusExclusionConditions[i].down('grid').getStore());
					} else {
						r.customerExclusionCondition = null;
					}
					break;
			}
		}

		return r;
	},

	getIdsForSaveFromStore: function (store, propertyName) {
		const result = []
		store.each(function (record) {
			result.push(record.get(propertyName));
		});
		return result;
	},

	onBonusExclusionConditionItemDeleteClick: function (cmp, event) {
		if (!event.record) {
			return;
		}
		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				event.record.store.remove(event.record);
			}
		});
	}
});
