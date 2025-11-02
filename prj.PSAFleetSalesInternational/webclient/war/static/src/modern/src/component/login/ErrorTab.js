/**
 * Error Tab
 *
 * @author bretislav.kindl
 * @since 10.08.2022
 */
Ext.define('PSAFS.component.login.ErrorTab', {
	extend: 'PSAFS.component.AbstractView',
	alias: 'widget.psafsErrorTab',

	config: {
		errorMsg: ''
	},

	title: 'Error',

	initialize: function () {
		this.callParent(arguments);

		if(this.getErrorMsg()){
			this.add({
				xtype: 'container',
				html: this.getErrorMsg()
			})
		}
	},

});