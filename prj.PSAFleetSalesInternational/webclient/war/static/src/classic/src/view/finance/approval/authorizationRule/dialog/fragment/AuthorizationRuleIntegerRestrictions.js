/**
 * Authorization Rule Integer Restrictions
 *
 * @author petr.darbujan
 * @since 11.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleIntegerRestrictions', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsAuthorizationRuleIntegerRestrictions',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.Table'
	],

	uses: [
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleIntegerRestrictionITOModel'  //PDA it must be here  validation

	],

	boxLabel: null,

	unit: null,

	config: {
		/**@type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleIntegerRestrictionOTO | null}*/
		value: null
	},

	layout: {
		type: 'table',
		columns: 4
	},

	/**
	 *
	 * @param {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleIntegerRestrictionOTO} value
	 */
	updateValue: function (value) {
		if (!value) {
			return;
		}
		this.removeAll();

		let fieldWidth = 140, disabled = this.lookupController().getView().getMode() === 'view';
		let checkBox = this.add({
			xtype: 'checkbox',
			boxLabel: this.boxLabel,
			value: value.restrictionActive,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			listeners: {
				change: function (checkBox, value) {
					if (checkBox.disabled) {
						return;
					}
					checkBox.operatorField.setDisabled(!value);
					checkBox.valueField.setDisabled(!value);

					if (value) {
						checkBox.operatorField.setValue(checkBox.operatorField.defaultOperator);
						(checkBox.operatorField.store.count() > 1)
							? checkBox.operatorField.focus()
							: checkBox.valueField.focus();
					} else {
						checkBox.operatorField.setValue(null);
						checkBox.valueField.setValue(null);
					}
				}
			},
			defaultBindProperty: null,
			disabled: disabled,
			width: fieldWidth
		});
		checkBox.operatorField = this.add({
			xtype: 'bcKeyValueCombo',
			store: {
				type: 'bcKeyValueStore',
				proxy: {
					type: 'memory'
				},
				data: value.availableOperatorList
			},
			value: (value.restrictionActive)
				? value.operator
				: null,
			defaultOperator: value.operator,
			allowBlank: false,
			modeBehavior: (value.restrictionActive)
				? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
			defaultBindProperty: null,
			disabled: disabled || !value.restrictionActive,
			width: fieldWidth/2
		});
		checkBox.valueField = this.add({
			xtype: 'bcNumberField',
			value: value.value,
			allowBlank: false,
			modeBehavior: (value.restrictionActive)
				? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
			defaultBindProperty: null,
			disabled: disabled || !value.restrictionActive,
			width: fieldWidth/2
		});
		this.add({
			xtype: 'component',
			html: this.unit,
			margin: '0 10',
			flex: 1
			//width: fieldWidth
		});
	},

	/**
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleIntegerRestrictionITO | null}
	 */
	getRestrictionITO: function () {
		let r = null;
		const checkBox = this.down('checkbox');
		if (checkBox.checked) {
			r = {
				operator: BC.utils.RecordUtils.idOf(checkBox.operatorField.value),
				value: checkBox.valueField.getValue()
			};
		}
		return r;
	}

});