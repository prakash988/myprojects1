/**
 * Datefield override to support mandant styling
 *
 * @author adam.dressler
 * @since 25.05.2018
 */

Ext.define('PSAFS.overrides.Date', {
	override: 'Ext.form.field.Date',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	config: {
		highlight: true
	},

	initComponent: function () {
		this.callParent(arguments);
		this.getHighlight();
		this.addCls(this.getMandantUI());

		var picker = this.getPicker();
		if (picker) {
			picker.on("blur", function (picker, event) {
					this.fireEvent('blur', this, event);
				},
				this
			);
		}
	},

	/**
	 * @private
	 */
	onBlur: function (e) {
		var me = this,
			container = me.ownerFocusableContainer;

		me.hasFocus = false;

		if (me.beforeBlur && !me.beforeBlur.$emptyFn) {
			me.beforeBlur(e);
		}

		if (container) {
			container.beforeFocusableChildBlur(me, e);
		}

		me.removeFocusCls(e);

		if (me.hasListeners.blur && !this.getPicker().isVisible(true)) {
			me.fireEvent('blur', me, e);
		}

		if (me.postBlur && !me.postBlur.$emptyFn) {
			me.postBlur(e);
		}

		if (container) {
			container.afterFocusableChildBlur(me, e);
		}
	},

	getMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('datefield-', mandantContext);
	}
});