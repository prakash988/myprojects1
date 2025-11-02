/**
 * Button Request
 *
 * @author bretislav.kindl
 * @since 17.08.2022
 */
Ext.define('PSAFS.component.button.ButtonMandant', {
	extend: 'PSAFS.component.button.ButtonTemplate',
	alias: 'widget.psafsButtonMandant',

	tpl: new Ext.Template([
		'<span class="mandant-icon-outer-wrap"><i class="{mandantCls}"></i></span><span class="text-wrap"><span class="date-line">{date}</span><span class="text-line">{text}</span></span><span class="icon-outer-wrap"><i class="fa fa-caret-right"></i></span>'
	]),
});