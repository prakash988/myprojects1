/**
 * Customer ContractBody CarModel CellEditing - plugin
 *
 * @author petr.darbujan
 * @since 02.05.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractBodyCarModelCellEditing', {
	extend: 'BC.component.grid.plugin.CellEditingPlugin',
	alias: 'plugin.psafsCustomerContractBodyCarModelCellEditing',

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.StringUtils',
		'PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel'
	],

	clicksToEdit: 1,

	/**
	 * @private
	 */
	newRecordIdPrefix: 'New-',

	listeners: {

		beforeedit: function (editor, e) {
			var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata;

			if (editor.grid.getMode() === BC.utils.BehaviorUtils.modes.view) {
				return false;
			}

			if (e.column.dataIndex === m.carModelName.name) {
				if (BC.utils.BehaviorUtils.isEnabled(e.record.get(m.carModelModificationPermissionLevel.name))) {
					editor.grid.lookupController().onCustomCarModelEdit();
				}
				return false;
			}

			if (e.column.dataIndex === m.carModelComment.name && !BC.utils.BehaviorUtils.isEnabled(e.record.get(m.carModelCommentModificationPermissionLevel.name))) {
				return false;
			}

			if (e.column.dataIndex === m.carCount.name && !BC.utils.BehaviorUtils.isEnabled(e.record.get(m.carCountModificationPermissionLevel.name))) {
				return false;
			}
			if (e.column.dataIndex === m.discount.name) {
				if (BC.utils.BehaviorUtils.isEnabled(e.record.get(m.discountModificationPermissionLevel.name))) {
					if (e.record.get(m.carCountRequired.name) === true && Ext.isEmpty(e.record.get(m.carCount.name))) {
						return false;
					}
				} else {
					return false;
				}
				if (e.record.get(m.carBonusApplicationApplied.name)) {
					return editor.grid.lookupController().resolveContractBonusCarApplicationOverlapping(function () {
						editor.startEdit(e.record, e.column);
					});
				}
			}
			if (e.column.dataIndex === m.bonus.name) {
				if (BC.utils.BehaviorUtils.isEnabled(e.record.get(m.bonusModificationPermissionLevel.name))) {
					if (e.record.get(m.carCountRequired.name) === true && Ext.isEmpty(e.record.get(m.carCount.name)) && Ext.isEmpty(e.record.get(m.discount.name))) {
						return false;
					}
				} else {
					return false;
				}
				if (e.record.get(m.carBonusApplicationApplied.name)) {
					return editor.grid.lookupController().resolveContractBonusCarApplicationOverlapping(function () {
						editor.startEdit(e.record, e.column);
					});
				}
			}
			if (e.column.dataIndex === m.actionBonus.name && !BC.utils.BehaviorUtils.isEnabled(e.record.get(m.actionBonusModificationPermissionLevel.name))) {
				return false;
			}
			if (e.column.dataIndex === m.bonusComment.name && !BC.utils.BehaviorUtils.isEnabled(e.record.get(m.bonusCommentModificationPermissionLevel.name))) {
				return false;
			}
			if (e.column.dataIndex === m.advertisingSubsidy.name
				&& !BC.utils.BehaviorUtils.isEnabled(editor.grid.lookupViewModel().get('contractDetail.advertisingSubsidyDataModificationPermissionLevel'))) {
				return false;
			}

			//WKZ steps: start with
			if (Ext.String.startsWith(e.column.dataIndex, 'advertisingSubsidy', false)
				&& !BC.utils.BehaviorUtils.isEnabled(editor.grid.lookupViewModel().get('contractDetail.advertisingSubsidyDataModificationPermissionLevel'))) {
				return false;
			}
			if (e.column.dataIndex === m.actionCode.name && !BC.utils.BehaviorUtils.isEnabled(e.record.get(m.actionCodeModificationPermissionLevel.name))) {
				return false;
			}

		},


		edit: function (editor, e) {
			var vm = editor.grid.lookupViewModel(),
				m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata,
				v = vm.getView(),
				params,
				dataIndex, dataIndexNow, editorField; //It solves problem (PSAFS-1405),
													  // when user finishs editing with TAB then editor on next column doesn't have value
													  // because editor-field is created/displayed before there is known the result of "calculateDefaultCustomerContractBonus" request

			if (e.column.dataIndex === m.carCount.name) {
				var discount = e.record.get(m.discount.name),
					isDiscountEditable = BC.utils.BehaviorUtils.isEnabled(e.record.get(m.discountModificationPermissionLevel.name));

				if ((Ext.isEmpty(e.value) || e.value === 0) && e.record.get(m.carCountRequired.name)) {
					if (isDiscountEditable) {
						e.record.set(m.discount.name, null);
					}
					if (BC.utils.BehaviorUtils.isEnabled(e.record.get(m.bonusModificationPermissionLevel.name))) {
						e.record.set(m.bonus.name, null);
					}
				}
				//updateTotalCount();
				if (editor.grid.hasListener('carcountchanged')) {
					editor.grid.fireEvent('carcountchanged');
				}
				/* calculate the default discount value */
				if (e.value > 0 && Ext.isEmpty(discount) && isDiscountEditable) {

					// calculate default customer contract bonus
					params = {
						customerContractCarModelBonusId: e.record.get(m.customerContractConditionCarModelId.name),
						mandantContext: vm.get('mandantContext')
					};

					if (BC.utils.StringUtils.startsWith(params.customerContractCarModelBonusId, this.newRecordIdPrefix)) {
						params.customerContractCarModelBonusId = null;
					}

					Ext.suspendLayouts();
					dataIndex = editor.activeColumn.dataIndex;
					BC.utils.RequestUtils
						.ajax({
							url: 'customer/calculateDefaultCustomerContractBonus.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
							tContext: vm.get('tContext'),
							context: {
								mandantContext: vm.get('mandantContext')
							}
						})
						.then(function (result) {
								if (result.success) {
									e.record.set(m.discount.name, result.customerContractDiscount);
									e.record.set(m.bonus.name, /* */ result.customerContractBonus);
									e.record.set(m.actionBonus.name, result.customerContractActionBonus);
									dataIndexNow = (e.grid.editingPlugin.activeColumn) ? e.grid.editingPlugin.activeColumn.dataIndex : null;
									if (dataIndexNow && dataIndexNow !== dataIndex) {
										editorField = e.grid.editingPlugin.activeEditor.field;
										if (dataIndexNow === m.discount.name && editorField) {
											editorField.setValue(e.record.get(m.discount.name))
										}
										if (dataIndexNow === m.bonus.name && editorField) {
											editorField.setValue(e.record.get(m.bonus.name))
										}
										if (dataIndexNow === m.actionBonus.name && editorField) {
											editorField.setValue(e.record.get(m.actionBonus.name))
										}
									}
								}
							}
						)
						.always(function () {
							v.setLoading(false);
							Ext.resumeLayouts(true);
						})
						.done();
				}
			}

			if (e.column.dataIndex === m.discount.name) {

				if (Ext.isEmpty(e.value)) {
					e.record.set(m.bonus.name, null);
					e.record.set(m.actionBonus.name, null);
					return;
				}

				params = {
					customerContractCarModelBonusId: e.record.get(m.customerContractConditionCarModelId.name),
					discount: e.value,
					mandantContext: vm.get('mandantContext')
				};

				if (BC.utils.StringUtils.startsWith(params.customerContractCarModelBonusId, this.newRecordIdPrefix)) {
					params.customerContractCarModelBonusId = null;
				}

				// calculate customer contract bonuses
				Ext.suspendLayouts();
				dataIndex = editor.activeColumn.dataIndex;
				v.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'customer/calculateCustomerContractBonus.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext'),
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
							if (result.success) {
								e.record.set(m.bonus.name, /* */ result.customerContractBonus);
								e.record.set(m.actionBonus.name, result.customerContractActionBonus);
								dataIndexNow = (e.grid.editingPlugin.activeColumn) ? e.grid.editingPlugin.activeColumn.dataIndex : null;
								if (dataIndexNow && dataIndexNow !== dataIndex) {
									editorField = e.grid.editingPlugin.activeEditor.field;
									if (dataIndexNow === m.bonus.name && editorField) {
										editorField.setValue(e.record.get(m.bonus.name))
									}
									if (dataIndexNow === m.actionBonus.name && editorField) {
										editorField.setValue(e.record.get(m.actionBonus.name))
									}
								}
							}
						}
					)
					.always(function () {
						v.setLoading(false);
						Ext.resumeLayouts(true);
					})
					.done();
			}
		},

		validateedit: function (editor, e) {
			var record = e.record,
				value = e.value,
				valid;

			if (e.column.isAdvertisingSubsidy) {
				valid = e.grid.lookupController().resolveAdvertisingSubsidyStepEditing(e.column.dataIndex, function () {
					record.set(e.column.dataIndex, value);
				});
				if (!valid) {
					e.cancel = true;
				}
				return valid;
			}

		}
	}
});