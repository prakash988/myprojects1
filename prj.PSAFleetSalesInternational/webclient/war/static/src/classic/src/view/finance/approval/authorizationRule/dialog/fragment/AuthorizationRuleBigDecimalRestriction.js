/**
 * Authorization Rule Big Decimal Restriction
 *
 * @author petr.darbujan
 * @since 22.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBigDecimalRestriction', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsAuthorizationRuleBigDecimalRestriction',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.Table',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.NumberUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBigDecimalRestrictionITOModel' //PDA It must be here - validation
	],

	/**
	 * @property {String} listType: 'gcrvAmountRestriction' or 'gcrvPercentageRestriction' or 'gcrvGapRestriction'
	 */
	listType: null,

	config: {
		/**@type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO[]}*/
		value: null,

		/**
		 * @cfg {BC.store.KeyValueStore} supportedOperatorListStore
		 */
		supportedOperatorListStore: null,

		/** @cfg {String}  currencySymbol - it is required for {@link #listType} = 'gcrvAmountRestriction' or 'gcrvGapRestriction' */
		currencySymbol: null
	},

	layout: {
		type: 'table',
		columns: 4
	},

	/**
	 *
	 * @param {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO} val
	 */
	updateValue: function (val) {
		this.checkListType();
		if (val && (this.listType === 'gcrvAmountRestriction' || this.listType === 'gcrvGapRestriction') && !this.getCurrencySymbol()) {
			return;
		}
		this.removeAll();
		if (!val) {
			return;
		}

		let fieldWidth = 160, disabled = this.lookupController().getView().getMode() === 'view';

		let boxLabel;
		let unit;
		switch (this.listType) {
			case 'gcrvAmountRestriction':
				boxLabel = Ext.String.format(PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBigDecimalRestriction.GCRVAMOUNTRESTRICTION_BOXLABEL, this.getCurrencySymbol());
				unit = Ext.String.format(PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBigDecimalRestriction.GCRVAMOUNTRESTRICTION_UNIT, this.getCurrencySymbol());
				break;
			case 'gcrvPercentageRestriction':
				boxLabel = PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBigDecimalRestriction.GCRVPERCENTAGERESTRICTION_BOXLABEL;
				unit = PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBigDecimalRestriction.GCRVPERCENTAGERESTRICTION_UNIT;
				break;
			case 'gcrvGapRestriction':
				boxLabel = Ext.String.format(PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBigDecimalRestriction.GCRVGAPRESTRICTION_BOXLABEL, this.getCurrencySymbol());
				unit = Ext.String.format(PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBigDecimalRestriction.GCRVGAPRESTRICTION_UNIT, this.getCurrencySymbol());
				break;
		}

		let checkBox = this.add({
			xtype: 'checkbox',
			boxLabel: boxLabel,
			value: val.restrictionActive,
			//inputValue: val.mandantId,
			//fieldIdent: val.fieldIdent,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			listeners: {
				change: function (checkBox, value) {
					if (checkBox.disabled) {
						return;
					}
					checkBox.operatorField.setDisabled(!value);
					checkBox.numberField.setDisabled(!value);

					if (value) {
						(checkBox.operatorField.store.count() === 1)
							? checkBox.operatorField.setValue(checkBox.operatorField.store.getAt(0).getId())
							: (checkBox.operatorField.store.count() > 1)
								? checkBox.operatorField.focus()
								: checkBox.numberField.focus();
					} else {
						checkBox.operatorField.setValue(null);
						checkBox.numberField.setValue(null);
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
				data: val.availableOperatorList
			},
			value: (val.restrictionActive)
				? val.operator
				: null,
			defaultOperator: val.operator,
			allowBlank: false,
			modeBehavior: (val.restrictionActive)
				? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
			defaultBindProperty: null,
			disabled: disabled || !val.restrictionActive,
			width: fieldWidth / 2
		});
		checkBox.numberField = this.add({
			xtype: 'bcNumberField',
			value: val.value,
			allowBlank: false,
			modeBehavior: (val.restrictionActive)
				? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
			defaultBindProperty: null,
			minValue: val.minValue,
			maxValue: val.maxValue,
			format: BC.utils.NumberUtils.formats.DECIMAL,
			disabled: disabled || !val.restrictionActive,
			width: fieldWidth / 2
		});

		this.add({
			xtype: 'component',
			html: unit,
			margin: '0 10',
			width: 200
			//width: fieldWidth
		});

	},

	updateCurrencySymbol: function (value) {
		if (!this.items.items.length) {
			this.updateValue(this.getValue());
		}
	},


	/**
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBigDecimalRestrictionITO | null}
	 */
	getRestrictionITO: function () {
		const checkBox = this.down('checkbox');
		/** @type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBigDecimalRestrictionITO | null} */
		let r = null;
		if (checkBox.checked) {
			r = {
				operator: BC.utils.RecordUtils.idOf(checkBox.operatorField.value),
				value: checkBox.numberField.getValue()
			};
		}
		return r;
	},

	checkListType: function () {
		if (this.listType === null
			|| this.listType === 'gcrvAmountRestriction'
			|| this.listType === 'gcrvGapRestriction'
			|| this.listType === 'gcrvPercentageRestriction') {
			return true;
		}
		throw this.getClassName() + ': Unsupported listType: ' + this.listType;
	}

});