/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 14.12.2018
 */
Ext.define('SDSC.component.Link', {
	extend: 'Ext.form.Display',
	alias: 'widget.sdscLink',

	requires: [
		'BC.utils.LinkUtils'
	],

	labelWidth: 0,
	encodeHtml: false,

	config: {
		isPrimary: true,
		/**
		 * {Function/String}
		 */
		callback: Ext.emptyFn
	},

	constructor: function () {
		this.callParent(arguments);

		this.setRenderer(this.linkRenderer);
		if (this.getConfig('isPrimary')) {
			this.setCls('primary-link');
		} else {
			this.setCls('secondary-link');
		}
	},

	linkRenderer: function (value) {
		return BC.utils.LinkUtils.generateLink(value, this.getCallback().call(this, value))
	}
});