/**
 * Protocol Discount CarModel List CellEditing
 *
 * @author priyanka.khatawate
 * @since 11-11-2020
 */
Ext.define('PSAFS.view.protocol.detail.discount.ProtocolDiscountCarModelListCellEditing', {
	extend: 'BC.component.grid.plugin.CellEditingPlugin',
	alias: 'plugin.psafsProtocolDiscountCarModelListCellEditing',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.common.CellValueOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel',
		'PSAFS.view.protocol.detail.discount.ProtocolDiscountSubTabController'
	],

	listeners: {

		beforeedit: function (editor, e) {
			const m = PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata,
				columnEditor = this.getEditor(e.record, e.column).field;

			if (editor.grid.getMode() === BC.utils.BehaviorUtils.modes.view) {
				return false;
			}

			if (e.column.dataIndex === m.carCount.name) {
				/** @type {PSAFS.common.IntegerCellValueOTO} */
				const originalValue = e.originalValue;
				if (BC.utils.BehaviorUtils.isEnabled(originalValue.modificationPermissionLevel)) {
					columnEditor.setMaxValue(originalValue.maxValue);
					columnEditor.setMinValue(originalValue.minValue);
					return true;
				}
			}
			if (e.column.dataIndex === m.discount.name) {
				/** @type {PSAFS.common.IntegerCellValueOTO} */
				const originalValue = e.originalValue;
				if (BC.utils.BehaviorUtils.isEnabled(originalValue.modificationPermissionLevel)) {
					columnEditor.setMaxValue(originalValue.maxValue);
					columnEditor.setMinValue(originalValue.minValue);
					return true;
				}
			}
			if (e.column.dataIndex === m.discountType.name) {
				/** @type {PSAFS.common.IntegerCellValueOTO} */
				const originalValue = e.originalValue;
				if (BC.utils.BehaviorUtils.isEnabled(originalValue.modificationPermissionLevel)) {
					columnEditor.setValue(originalValue.value);
					return true;
				}
			}
			if (e.column.dataIndex === m.dealerRestMargin.name || e.column.dataIndex === m.dealerRestMarginAmount.name) {
				/** @type {PSAFS.common.BigDecimalCellValueOTO} */
				const originalValue = e.originalValue;
				if (BC.utils.BehaviorUtils.isEnabled(originalValue.modificationPermissionLevel)) {
					columnEditor.setMaxValue(originalValue.maxValue);
					columnEditor.setMinValue(originalValue.minValue);
					return true;
				}
			}
			if (e.column.dataIndex === m.carModelComment.name) {
				/** @type {PSAFS.common.StringCellValueOTO} */
				const originalValue = e.originalValue;
				if (BC.utils.BehaviorUtils.isEnabled(originalValue.modificationPermissionLevel)) {
					return true;
				}
			}
			if (e.column.dataIndex === m.premiumComment.name) {
				/** @type {PSAFS.common.StringCellValueOTO} */
				const originalValue = e.originalValue;
				if (BC.utils.BehaviorUtils.isEnabled(originalValue.modificationPermissionLevel)) {
					return true;
				}
			}

			return false;
		},

		edit: function (editor, e) {
			const m = PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata,
				controller = editor.grid.lookupController(),
				protocolCarModelId = e.record.get('protocolCarModelId');

			if (e.column.dataIndex === m.carCount.name) {
				const carCountRecord = e.record.get('carCount'),
					carCount = carCountRecord.value,
					changeTimestamp = carCountRecord.changeTimestamp;
				if(e.originalValue.value !== carCount){
					controller.doModifyCarCount(carCount, protocolCarModelId, changeTimestamp)
				}
			} else if (e.column.dataIndex === m.carModelComment.name) {
				const carModelCommentRecord = e.record.get('carModelComment'),
					carModelComment = carModelCommentRecord.value,
					changeTimestamp = carModelCommentRecord.changeTimestamp;
				controller.doModifyCarModelComment(carModelComment, protocolCarModelId, changeTimestamp)
			} else if (e.column.dataIndex === m.discount.name) {
				const discountRecord = e.record.get('discount'),
					discount = discountRecord.value,
					changeTimestamp = discountRecord.changeTimestamp;
				controller.doModifyDiscount(discount, protocolCarModelId, changeTimestamp)
			} else if (e.column.dataIndex === m.discountType.name) {
				const discountRecord = e.record.get('discountType'),
					discountType = discountRecord.value,
					changeTimestamp = discountRecord.changeTimestamp;
				controller.doModifyDiscountType(discountType, protocolCarModelId, changeTimestamp)
			} else if (e.column.dataIndex === m.dealerRestMargin.name) {
				const record = e.record.get('dealerRestMargin'),
					value = record.value,
					changeTimestamp = record.changeTimestamp;
				controller.doModifyDealerRestMargin(value, protocolCarModelId, changeTimestamp)
			} else if (e.column.dataIndex === m.dealerRestMarginAmount.name) {
				const record = e.record.get('dealerRestMarginAmount'),
					value = record.value,
					changeTimestamp = record.changeTimestamp;
				controller.doModifyDealerRestMarginAmount(value, protocolCarModelId, changeTimestamp)
			} else if (e.column.dataIndex === m.premiumComment.name) {
				const premiumCommentRecord = e.record.get('premiumComment'),
					premiumComment = premiumCommentRecord.value,
					changeTimestamp = premiumCommentRecord.changeTimestamp;
				controller.doModifyPremiumComment(premiumComment, protocolCarModelId, changeTimestamp)
			}
		}
	},

	/**
	 * @inheritDoc
	 */
	getObjectRecordValue: function (recordValue, editorValue) {
		recordValue[PSAFS.modelGen.common.CellValueOTOModel.metadata.value.name] = editorValue;
		return recordValue;
	},

	beforeEdit: function (field) {
		const m = PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata;
		if(field.originalValue.hasOwnProperty('value')){
			field.value = field.originalValue.value;
		}
		if (field.column.dataIndex === m.protocolCarModelVersionCount.name) {
			if (field.grid.getMode() === BC.utils.BehaviorUtils.modes.view) {
				return false;
			}
			if (BC.utils.BehaviorUtils.isEnabled(field.record.get(m.carModelVersionAssignmentModificationPermissionLevel.name))) {
				field.view.up('psafsProtocolDiscountSubTab').lookupController().openCarModelVersionAssignmentDialog(field.record);
			}
			return false;
		}
		else if (field.column.dataIndex === m.protocolCarModelOptionCount.name) {
			if (field.grid.getMode() === BC.utils.BehaviorUtils.modes.view) {
				return false;
			}
			if (BC.utils.BehaviorUtils.isEnabled(field.record.get(m.carModelOptionAssignmentModificationPermissionLevel.name))) {
				field.view.up('psafsProtocolDiscountSubTab').lookupController().openCarModelOptionAssignmentDialog(field.record);
			}
			return false;
		}
	}
});