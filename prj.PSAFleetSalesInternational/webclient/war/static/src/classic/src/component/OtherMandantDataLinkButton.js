/**
 * OtherMandantDataLinkOTO
 *
 * @author petr.darbujan
 * @since 12.10.2018
 */
Ext.define('PSAFS.component.OtherMandantDataLinkButton', {
	extend: 'BC.component.Button',
	alias: 'widget.psafsOtherMandantDataLinkButton',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'PSAFS.utils.mandant.MandantLinkUtils'
	],

	config: {
		/**
		 *  @cfg {PSAFS.common.OtherMandantDataLinkOTO|null} otherMandantDataLink
		 */
		otherMandantDataLink: undefined,

		/**
		 * @cfg {'CUSTOMER'|'DEALER'} target
		 */
		linkTarget: undefined
	},

	initComponent: function () {
		this.callParent(arguments);

		if(typeof this.getFormLine !== "undefined" && typeof this.initialConfig.formLine !== "undefined")
		if (this.getFormLine() || this.initialConfig.formLine) { // temporary solution, getFormLine() returns null
			this.addCls(this.getMandatnCls('formLine-link-button-'));
			this.addCls('formLine-link-button-' + Ext.browser.name);
		}
	},

	/**
	 *
	 * @param {PSAFS.common.OtherMandantDataLinkOTO} newValue
	 */
	updateOtherMandantDataLink: function (newValue) {
		this.setBehavior(newValue ? BC.utils.BehaviorUtils.behaviors[newValue.dataLinkPermissionLevel] : BC.utils.BehaviorUtils.behaviors.HIDDEN);
		if (Ext.isEmpty(newValue)) {
			return;
		}

		this.setIconCls((newValue.userContextCode === 'P')
			? 'peugeot-icon'
			: (newValue.userContextCode === 'C')
				? 'citroen-icon'
				: 'ds-icon');

		this.setTooltip(newValue.linkedDataLabel);
	},

	/**
	 * @override
	 * @param {PSAFS.component.OtherMandantDataLinkButton} button
	 */
	handler: function (button) {
		PSAFS.utils.mandant.MandantLinkUtils.resolveMandantDataLinks([button.getOtherMandantDataLink()], this.getLinkTarget(), button.lookupController().getView());
	},

	getMandatnCls: function (cls) {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;

		cls = PSAFS.utils.MandantUtils.getMandantUI(cls, mandantContext);

		return cls
	}
});