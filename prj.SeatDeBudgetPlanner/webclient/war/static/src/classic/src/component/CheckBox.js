/**
 * Check Box with allow blank
 *
 * @author Vivek.gn
 * @since 26-05-2020
 */
Ext.define('SDBP.component.CheckBox', {
    extend: 'BC.component.form.CheckBox',
	alias: 'widget.sdbpCheckBox',


    config: {
		/**
		 * @cfg {Boolean} allowBlank
		 */
    	allowBlank: true
	},

	updateAllowBlank: function(val) {
    	if(val === false) {
    		this.setBoxLabel(this.boxLabel + "<span style='color: #ff0000; padding-left: 2px;'>*</span>");
		}
	}
});