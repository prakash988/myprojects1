/**
 * Override of message box confirm  and show method which allows to set custom UI for window and buttons inside
 *
 * @author adam.dressler
 * @since 27.10.2015
 */
Ext.define('PSAFS.overrides.MessageBox', {
	override: 'Ext.window.MessageBox',

	confirm: function (title, message, fn, context, scope) {

		if (Ext.isString(title)) {
			title = {
				title: title,
				icon: this.QUESTION,
				message: message,
				buttons: this.YESNO,
				callback: fn,
				scope: scope,
				context: context
			};
		}

		return this.show(title);
	}

});