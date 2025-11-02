/**
 * Authorization Rule Mandant Restriction
 *
 * @author petr.darbujan
 * @since 25.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleMandantRestriction', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsAuthorizationRuleMandantRestriction',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.Table',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleOverlappingWarning',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleMandantRestrictionITOModel' //PDA It must be here for the validation
	],

	/**
	 * @property {String} listType: 'commercialCarMandantRestrictionList' or 'passengerCarMandantRestrictionList'
	 */
	listType: null,

	config: {
		/**@type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleMandantRestrictionOTO[]}*/
		value: null
	},

	layout: {
		type: 'table',
		columns: 2
	},

	/**
	 *
	 * @param {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleMandantRestrictionOTO[]} value
	 */
	updateValue: function (value) {
		this.checkListType();
		if (!value) {
			return;
		}
		this.removeAll();

		this.add({ xtype: 'box', html: '<strong>' + this.title + ':</strong>', colspan: 2 });
		let val, fieldWidth = 120, disabled = this.lookupController().getView().getMode() === 'view';

		for (let i = 0; i < value.length; i++) {
			val = value[i];
			this.add({
				xtype: 'checkbox',
				boxLabel: val.mandantName,
				value: val.restrictionActive,
				inputValue: val.mandantId,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				defaultBindProperty: null,
				disabled: disabled,
				width: fieldWidth
			});
			this.add({
				xtype: 'psafsAuthorizationRuleOverlappingWarning',
				fieldIdent: val.fieldIdent
			});

		}
	},

	/**
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleMandantRestrictionITO[]}
	 */
	getRestrictionITO: function () {
		const checkboxes = this.query('checkbox'), r = [];
		let checkBox;
		for (let i = 0; i < checkboxes.length; i++) {
			checkBox = checkboxes[i];
			if (checkBox.checked) {
				r.push({
					mandantId: checkBox.inputValue,
				});
			}
		}
		return r;
	},


	checkListType: function () {
		if (this.listType === null || this.listType === 'commercialCarMandantRestrictionList' || this.listType === 'passengerCarMandantRestrictionList') {
			return true;
		}
		throw this.getClassName() + ': Unsupported listType: ' + this.listType;
	}

});