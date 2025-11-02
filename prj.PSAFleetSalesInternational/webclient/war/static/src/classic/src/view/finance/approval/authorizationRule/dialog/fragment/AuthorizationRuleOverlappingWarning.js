/**
 * Authorization Rule Overlapping Warning
 *
 * @author petr.darbujan
 * @since 27.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleOverlappingWarning', {
	extend: 'Ext.Component',
	alias: 'widget.psafsAuthorizationRuleOverlappingWarning',

	requires: [
		'Ext.tip.ToolTip',
		'PSAFS.i18n'
	],

	/** @property  {String} fieldIdent - not null */
	fieldIdent: null,

	/** @property {String} tooltipText */
	tooltipText: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleOverlappingWarning.OVERLAPPING_WARNING_TOOLTIP + ': ',


	config: {

		/**
		 * @cfg {String} tooltip
		 */
		tooltip: undefined,

	},


	cls: "fas fa-exclamation-triangle",
	style: 'color: red',
	hidden: true,
	width: 30,
	margin: '0 4',

	applyTooltip: function (newTooltip, oldTooltip) {

		if (this.rendered) {
			if (!newTooltip) {
				if (oldTooltip) {
					oldTooltip.destroy();
				}
				return newTooltip;
			}

			oldTooltip = oldTooltip || new Ext.tip.ToolTip({
				trackMouse: true,
				target: this.getEl()
			});

			oldTooltip.update(this.tooltipText + newTooltip);
			return oldTooltip;

		} else {
			let listeners = { render: this.setTooltip.bind(this, newTooltip, oldTooltip) };
			this.un(listeners);
			this.on(listeners);
			return undefined;
		}
	}
});