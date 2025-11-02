/**
 * Button Request
 *
 * @author bretislav.kindl
 * @since 17.08.2022
 */
Ext.define('PSAFS.component.button.ButtonRequest', {
	extend: 'PSAFS.component.button.ButtonTemplate',
	alias: 'widget.psafsButtonRequest',

	requires: [
		'BC.utils.NumberUtils',
		'Ext.util.Format'
	],

	tpl: new Ext.XTemplate(
		'<span class="request-number-icon-outer-wrap"><span class="request-number-icon-inner-wrap" style="background-color: {bg_color};">{[this.formatNumber(values.requestCount)]}</span></span><span class="text-wrap"><span class="text-line">{text}</span></span><span class="icon-outer-wrap"><i class="fa fa-caret-right"></i></span>'
	,{
		formatNumber: function(value){
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER);
		}
	}),
});