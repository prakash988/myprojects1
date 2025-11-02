/**
 * Anfrage car list container
 *
 * @author roman.klimes
 * @since 28.03.2023
 */
Ext.define('HDSM.component.anfrage.AnfrageCarListContainer', {
	extend: 'Ext.Component',
	alias: 'widget.hdsmAnfrageCarListContainer',

	requires: [
		'HDSM.i18n',
		//'HDSM.modelGen.kulanz.kulanz.AnfrageFahrzeuglisteErgebnisOTOModel'
	],

	/**
	 * @event download
	 * Fires whenever the user clicks the link "here" within the template.
	 * @param {BC.LocalizedEnumOTO|String} ergebnis (AnfrageFahrzeuglisteErgebnis)
	 */

	// tpl: [
	// 	'<tpl if="!(values.length)">',
	// 	'<tpl else>',
	// 	'	<tpl for=".">',
	// 	`	{% var count = values.${HDSM.modelGen.kulanz.kulanz.AnfrageFahrzeuglisteErgebnisOTOModel.metadata.count.name}; %}`,
	// 	`	{% var ergebnis = values.${HDSM.modelGen.kulanz.kulanz.AnfrageFahrzeuglisteErgebnisOTOModel.metadata.ergebnis.name}; %}`,
	// 	`	{% var message = values.${HDSM.modelGen.kulanz.kulanz.AnfrageFahrzeuglisteErgebnisOTOModel.metadata.message.name}; %}`,
	// 	'		<li>{[message]}</li>',
	// 	'		<tpl if="count">',
	// 	'			<div>', Ext.String.format(HDSM.i18n.text.DOWNLOAD_CAR_LIST_TEXT,
	// 	`			<a href="javascript:void(0);" onclick="{[this.getFireEventFn(ergebnis)]}">${HDSM.i18n.text.HIER}</a>`), '</div>',
	// 	'		</tpl>',
	// 	'		<br/>',
	// 	'	</tpl>',
	// 	'</tpl>',
	// 	{
	// 		getFireEventFn: function (ergebnis) {
	// 			return `Ext.getCmp(Ext.get(this).up(\'div[id]\').getId()).fireEvent(\'download\', \'${ergebnis}\')`;
	// 		}
	// 	}
	// ]
});