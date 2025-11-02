/**
 * Datefield override to support mandant styling
 *
 * @author adam.dressler
 * @since 25.05.2018
 */

Ext.define('HDSM.overrides.Date', {
	override: 'Ext.form.field.Date',


	initComponent: function () {
		this.callParent(arguments);
		const picker = this.getPicker();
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
		const me = this;
		const container = me.ownerFocusableContainer;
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
	}


});