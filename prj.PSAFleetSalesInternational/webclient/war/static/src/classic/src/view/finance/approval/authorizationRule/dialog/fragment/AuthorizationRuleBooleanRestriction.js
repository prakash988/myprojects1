/**
 * Authorization Rule Boolean Restriction
 *
 * @author petr.darbujan
 * @since 25.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBooleanRestriction', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsAuthorizationRuleBooleanRestriction',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.utils.BehaviorUtils',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.Table',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBooleanRestrictionITOModel' //PDA It must be here - validation
	],

	boxLabel: null,

	name: null,

	config: {
		/**@type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBooleanRestrictionOTO, | null}*/
		value: null
	},

	layout: {
		type: 'table',
		columns: 3
	},

	/**
	 *
	 * @param {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBooleanRestrictionOTO} value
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
					checkBox.valueField.setDisabled(!value);

					(value)
						? checkBox.valueField.focus()
						: checkBox.valueField.setValue(null);
				}
			},
			defaultBindProperty: null,
			disabled: disabled,
			width: fieldWidth
		});
		checkBox.valueField = this.add({
			xtype: 'bcBooleanCombo',
			// store: {
			// 	type: 'bcKeyValueStore',
			// 	proxy: {
			// 		type: 'memory'
			// 	},
			// 	data: val.availableOperatorList
			// },
			value: value.value,
			allowBlank: false,
			modeBehavior: (value.restrictionActive)
				? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
			defaultBindProperty: null,
			disabled: disabled || !value.restrictionActive,
			width: fieldWidth
		});

	},

	/**
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBooleanRestrictionITO | null}
	 */
	getRestrictionITO: function () {
		const checkBox = this.query('checkbox');
		if (checkBox.checked) {
			return {
				value: checkBox.inputValue,
			};
		}
		return null;
	}

});