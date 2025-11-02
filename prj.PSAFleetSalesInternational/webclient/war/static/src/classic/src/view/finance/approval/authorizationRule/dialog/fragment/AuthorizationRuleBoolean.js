/**
 * Authorization Rule Boolean Restriction
 *
 * @author petr.darbujan
 * @since 25.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBoolean', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsAuthorizationRuleBoolean',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.Table',
	],

	boxLabel: null,

	name: null,

	config: {
		/**@type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBooleanRestrictionOTO, | null}*/
		value: null
	},

	layout: {
		type: 'table',
		columns: 1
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

		let fieldWidth = 140;

		this.add({
			xtype: 'checkbox',
			boxLabel: this.boxLabel,
			value: value.restrictionActive,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
			defaultBindProperty: null,
			disabled: true,
			width: fieldWidth
		});


	},

	/**
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBooleanRestrictionITO | null}
	 */
	getRestrictionITO: function () {
		const checkBox = this.down('checkbox');
		if (checkBox.checked) {
			return {
				value: true,
			};
		}
		return null;
	}

});