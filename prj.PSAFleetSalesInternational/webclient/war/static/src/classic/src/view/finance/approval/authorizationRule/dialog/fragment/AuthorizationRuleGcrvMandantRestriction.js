/**
 * Authorization Rule Gcrv Mandant Restriction
 *
 * @author petr.darbujan
 * @since 22.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleGcrvMandantRestriction', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsAuthorizationRuleGcrvMandantRestriction',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.Table',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleOverlappingWarning'
	],

	uses: [
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvMandantRestrictionITOModel'  //PDA it must be here - validation
	],

	title: null,

	subTitle: null,

	/**
	 * @property {String} listType: 'commercialCarMandantRestrictionList' or 'passengerCarMandantRestrictionList'
	 */
	listType: null,

	config: {
		/**@type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO[]} */
		value: null
	},

	layout: {
		type: 'table',
		columns: 4
	},

	/**
	 *
	 * @param {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO[]} value
	 */
	updateValue: function (value) {
		if (!value) {
			return;
		}
		this.removeAll();

		this.add({ xtype: 'box', html: '<strong>' + this.title + ':</strong>' });
		this.add({ xtype: 'box', html: '<strong>' + this.subTitle + ':</strong>', colspan: 3 });
		let val, fieldWidth = 120, disabled = this.lookupController().getView().getMode() === 'view';
		for (let i = 0; i < value.length; i++) {
			val = value[i];
			let checkBox = this.add({
				xtype: 'checkbox',
				boxLabel: val.mandantName,
				value: val.restrictionActive,
				inputValue: val.mandantId,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				listeners: {
					change: function (checkBox, value) {
						if (checkBox.disabled) {
							return;
						}
						checkBox.restrictionTypeField.setDisabled(!value);
						checkBox.valueField.setDisabled(!value);
						checkBox.overlappingWarningField.hide();

						if (value) {
							checkBox.restrictionTypeField.setSelection(checkBox.restrictionTypeField.defaultRestrictionType);
							(checkBox.restrictionTypeField.store.count() > 1)
								? checkBox.restrictionTypeField.focus()
								: checkBox.valueField.focus();

						} else {
							checkBox.restrictionTypeField.setValue(null);
							checkBox.valueField.setValue(null);
						}
					}
				},
				defaultBindProperty: null,
				disabled: disabled,
				width: fieldWidth
			});
			checkBox.restrictionTypeField = this.add({
				xtype: 'bcKeyValueCombo',
				checkBox: checkBox,
				store: {
					type: 'bcKeyValueStore',
					proxy: {
						type: 'memory'
					},
					data: val.availableRestrictionTypeList
				},
				value: (val.restrictionActive)
					? val.restrictionType
					: null,
				defaultRestrictionType: val.restrictionType,
				allowBlank: false,
				forceSelection: true,
				modeBehavior: (val.restrictionActive)
					? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				defaultBindProperty: null,
				disabled: disabled || !val.restrictionActive,
				width: fieldWidth,
				listeners: {
					select: function (comboBox, selection) {
						//if (comboBox.hasFocus || (comboBox.picker && comboBox.picker.hasFocus))
						const valueField = comboBox.checkBox.valueField;
						if (valueField) {
							if (!valueField.mode) {
								valueField.mode = this.up().mode;
							}
							if (!selection || selection && BC.utils.RecordUtils.idOf(selection) === PSAFS.EnumMetadata.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.constants.ALL.name) {
								valueField.setModeBehavior(BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
								valueField.setValue(null);
							} else {
								valueField.setModeBehavior(BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
							}
							comboBox.checkBox.overlappingWarningField.hide();
						}
					}
				}
			});
			checkBox.restrictionTypeField.checkBox = checkBox;
			checkBox.valueField = this.add({
				xtype: 'bcTextField',
				checkBox: checkBox,
				value: val.restrictionDescription,
				allowBlank: false,
				modeBehavior: (val.restrictionActive && BC.utils.RecordUtils.idOf(val.restrictionType) !== PSAFS.EnumMetadata.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.constants.ALL.name)
					? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				defaultBindProperty: null,
				disabled: disabled || !val.restrictionActive,
				width: fieldWidth,
				listeners: {
					change: function (field, value) {
						if (field.disabled) {
							return;
						}
						if (value) {
							field.checkBox.overlappingWarningField.hide();
						}
					}
				}
			});
			checkBox.overlappingWarningField = this.add({
				xtype: 'psafsAuthorizationRuleOverlappingWarning',
				fieldIdent: val.fieldIdent
			});
		}
	},

	// updateSupportedOperatorList: function(list){
	//
	// }

	/**
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO[]}
	 */
	getRestrictionITO: function () {
		const checkboxes = this.query('checkbox'), r = [];
		let checkBox;
		for (let i = 0; i < checkboxes.length; i++) {
			checkBox = checkboxes[i];
			if (checkBox.checked) {
				r.push({
					mandantId: checkBox.inputValue,
					restrictionType: BC.utils.RecordUtils.idOf(checkBox.restrictionTypeField.value),
					restrictionDescription: checkBox.valueField.getValue()
				});
			}
		}
		return r;
	}

});