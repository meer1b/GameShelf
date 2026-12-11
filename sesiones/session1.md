# Especificación de GameShelf

**Session ID:** ses_dade3e532ffeO8IudN66m56c8M
**Created:** 7/12/2026, 21:05:03
**Updated:** 7/12/2026, 21:06:16

---

## User

Escribe ESPECIFICACION.md en la raíz del proyecto GameShelf, una biblioteca personal de
videojuegos para Android (Kotlin, Jetpack Compose, Room, DataStore, un CSV en res/raw/).
Ideas ya decididas:
- Pantalla de perfil: nombre, edad, plataforma y géneros favoritos. Se guarda en DataStore.
- Pantalla de biblioteca: resumen, lista con filtro por estado y orden desde un menú desplegable.
- Estadísticas por género en una hoja inferior, con una función pura en el ViewModel y barras
  con Box. Esta funcionalidad la programo yo a mano: en la especificación solo la describes.
- Entidad Videojuego: nombre, plataforma, género, estado y valoración de 1 a 5.
- DataStore para: perfil, orden elegido e indicador juegos_cargados.
- El CSV de res/raw/ se carga una sola vez en Room.

El fichero tiene seis secciones, en este orden:
1. Descripción: qué hace la app y para quién.
2. Funcionalidades, numeradas.
3. Modelo de datos: entidades de Room con sus campos y tipos.
4. Qué se guarda en cada sitio y por qué: Room, DataStore, fichero o nada.
5. Pantallas: qué hay en cada una y cómo se pasa de una a otra.
6. Criterios de aceptación: una tabla con las columnas «Qué haces» y «Qué debe pasar».

No inventes funcionalidades que no estén en este mensaje. Si algo no está claro, márcalo con [PENDIENTE]. 

---

## Assistant

_Thinking:_

The user wants an ESPECIFICACION.md file in Spanish, six sections. Let me check the project structure first to be accurate about existing code.

Let me look at the repo quickly.

**Tool: shell**

**Input:**
```json
{
  "command": "Get-ChildItem -Recurse -File | Select-Object -ExpandProperty FullName",
  "workdir": "C:\\codigoPMDM\\tema2\\GameShelf"
}
```

C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-es-rUS_values-es-rUS.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-es_values-es.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-et_values-et.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-eu_values-eu.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-fa_values-fa.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-fi_values-fi.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-fr-rCA_values-fr-rCA.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-fr_values-fr.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-gl_values-gl.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-gu_values-gu.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-hi_values-hi.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-hr_values-hr.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-hu_values-hu.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-hy_values-hy.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-in_values-in.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-is_values-is.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-it_values-it.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-iw_values-iw.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ja_values-ja.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ka_values-ka.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-kk_values-kk.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-km_values-km.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-kn_values-kn.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ko_values-ko.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ky_values-ky.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-lo_values-lo.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-lt_values-lt.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-lv_values-lv.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-mk_values-mk.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ml_values-ml.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-mn_values-mn.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-mr_values-mr.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ms_values-ms.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-my_values-my.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-nb_values-nb.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ne_values-ne.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-nl_values-nl.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-or_values-or.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-pa_values-pa.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-pl_values-pl.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-pt-rBR_values-pt-rBR.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-pt-rPT_values-pt-rPT.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-pt_values-pt.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ro_values-ro.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ru_values-ru.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-si_values-si.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-sk_values-sk.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-sl_values-sl.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-sq_values-sq.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-sr_values-sr.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-sv_values-sv.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-sw_values-sw.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ta_values-ta.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-te_values-te.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-th_values-th.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-tl_values-tl.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-tr_values-tr.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-uk_values-uk.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-ur_values-ur.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-uz_values-uz.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-v30_values-v30.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-vi_values-vi.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-zh-rCN_values-zh-rCN.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-zh-rHK_values-zh-rHK.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-zh-rTW_values-zh-rTW.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values-zu_values-zu.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\values_values.arsc.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\xml_backup_rules.xml.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res\debug\mergeDebugResources\xml_data_extraction_rules.xml.flat
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\mergeDebugResources.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-af.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-am.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ar.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-as.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-az.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-b+sr+Latn.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-be.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-bg.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-bn.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-bs.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ca.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-cs.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-da.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-de.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-el.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-en-rAU.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-en-rCA.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-en-rGB.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-en-rIN.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-en-rXC.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-es-rUS.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-es.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-et.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-eu.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-fa.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-fi.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-fr-rCA.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-fr.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-gl.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-gu.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-hi.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-hr.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-hu.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-hy.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-in.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-is.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-it.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-iw.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ja.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ka.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-kk.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-km.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-kn.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ko.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ky.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-lo.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-lt.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-lv.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-mk.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ml.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-mn.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-mr.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ms.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-my.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-nb.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ne.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-nl.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-or.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-pa.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-pl.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-pt-rBR.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-pt-rPT.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-pt.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ro.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ru.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-si.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-sk.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-sl.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-sq.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-sr.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-sv.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-sw.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ta.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-te.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-th.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-tl.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-tr.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-uk.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-ur.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-uz.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-v30.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-vi.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-zh-rCN.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-zh-rHK.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-zh-rTW.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values-zu.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\multi-v2\values.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\merged_res_blame_folder\debug\mergeDebugResources\out\single\mergeDebugResources.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\navigation_json\debug\extractDeepLinksDebug\navigation.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\nested_resources_validation_report\debug\generateDebugResources\nestedResourcesValidationReport.txt
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_manifests\debug\processDebugManifestForPackage\AndroidManifest.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_manifests\debug\processDebugManifestForPackage\output-metadata.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\drawable\ic_launcher_background.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\drawable\ic_launcher_foreground.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-anydpi-v26\ic_launcher.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-anydpi-v26\ic_launcher_round.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-hdpi-v4\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-hdpi-v4\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-mdpi-v4\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-mdpi-v4\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-xhdpi-v4\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-xhdpi-v4\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-xxhdpi-v4\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-xxhdpi-v4\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-xxxhdpi-v4\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\mipmap-xxxhdpi-v4\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\values\values.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\xml\backup_rules.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\packaged_res\debug\packageDebugResources\xml\data_extraction_rules.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\8bccf450582406cd464ad2f7ec11f3f53ed660d7db29d314a96a7abdab131975_0.jar
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\8bccf450582406cd464ad2f7ec11f3f53ed660d7db29d314a96a7abdab131975_1.jar
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\8bccf450582406cd464ad2f7ec11f3f53ed660d7db29d314a96a7abdab131975_2.jar
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\8bccf450582406cd464ad2f7ec11f3f53ed660d7db29d314a96a7abdab131975_3.jar
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\8bccf450582406cd464ad2f7ec11f3f53ed660d7db29d314a96a7abdab131975_4.jar
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\8bccf450582406cd464ad2f7ec11f3f53ed660d7db29d314a96a7abdab131975_5.jar
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\com\example\gameshelf\ComposableSingletons$MainActivityKt.dex
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\com\example\gameshelf\MainActivity.dex
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\com\example\gameshelf\MainActivityKt.dex
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\com\example\gameshelf\ui\theme\ColorKt.dex
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\com\example\gameshelf\ui\theme\ThemeKt.dex
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\project_dex_archive\debug\dexBuilderDebug\out\com\example\gameshelf\ui\theme\TypeKt.dex
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\runtime_app_classes_jar\debug\bundleDebugClassesToRuntimeJar\classes.jar
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\runtime_symbol_list\debug\processDebugResources\R.txt
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\signing_config_versions\debug\writeDebugSigningConfigVersions\signing-config-versions.json
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\stable_resource_ids_file\debug\processDebugResources\stableIds.txt
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\stripped_native_libs\debug\stripDebugDebugSymbols\out\lib\arm64-v8a\libandroidx.graphics.path.so
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\stripped_native_libs\debug\stripDebugDebugSymbols\out\lib\armeabi-v7a\libandroidx.graphics.path.so
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\stripped_native_libs\debug\stripDebugDebugSymbols\out\lib\x86\libandroidx.graphics.path.so
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\stripped_native_libs\debug\stripDebugDebugSymbols\out\lib\x86_64\libandroidx.graphics.path.so
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\symbol_list_with_package_name\debug\generateDebugRFile\package-aware-r.txt
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\unit_test_lint_model\debug\generateDebugUnitTestLintModel\debug-artifact-dependencies.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\unit_test_lint_model\debug\generateDebugUnitTestLintModel\debug-artifact-libraries.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\unit_test_lint_model\debug\generateDebugUnitTestLintModel\debug.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\unit_test_lint_model\debug\generateDebugUnitTestLintModel\module.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\unit_test_lint_partial_results\debug\lintAnalyzeDebugUnitTest\out\lint-partial.xml
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\unit_test_lint_partial_results\debug\lintAnalyzeDebugUnitTest\out\ThreadConstraint\app\data
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\unit_test_lint_partial_results\debug\lintAnalyzeDebugUnitTest\out\ThreadConstraint\app\data0
C:\codigoPMDM\tema2\GameShelf\app\build\intermediates\unit_test_lint_partial_results\debug\lintAnalyzeDebugUnitTest\out\ThreadConstraint\app\data1
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\last-build.bin
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\inputs\source-to-output.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\inputs\source-to-output.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\inputs\source-to-output.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\inputs\source-to-output.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\inputs\source-to-output.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\inputs\source-to-output.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\inputs\source-to-output.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\package-parts.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\package-parts.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\package-parts.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\package-parts.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\package-parts.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\package-parts.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\package-parts.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\subtypes.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\subtypes.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\subtypes.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\subtypes.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\subtypes.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\subtypes.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\subtypes.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\supertypes.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\supertypes.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\supertypes.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\supertypes.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\supertypes.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\supertypes.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\jvm\kotlin\supertypes.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\counters.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\file-to-id.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\file-to-id.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\file-to-id.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\file-to-id.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\file-to-id.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\file-to-id.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\file-to-id.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\id-to-file.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\id-to-file.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\id-to-file.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\id-to-file.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\id-to-file.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\id-to-file.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\id-to-file.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\lookups.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\lookups.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\lookups.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\lookups.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\lookups.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\lookups.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\cacheable\caches-jvm\lookups\lookups.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugKotlin\classpath-snapshot\shrunk-classpath-snapshot.bin
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\last-build.bin
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\inputs\source-to-output.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\inputs\source-to-output.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\inputs\source-to-output.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\inputs\source-to-output.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\inputs\source-to-output.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\inputs\source-to-output.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\inputs\source-to-output.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-attributes.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\class-fq-name-to-source.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\internal-name-to-source.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\proto.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\jvm\kotlin\source-to-classes.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\counters.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\file-to-id.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\file-to-id.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\file-to-id.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\file-to-id.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\file-to-id.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\file-to-id.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\file-to-id.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\id-to-file.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\id-to-file.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\id-to-file.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\id-to-file.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\id-to-file.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\id-to-file.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\lookups.tab
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\lookups.tab.keystream
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\lookups.tab.keystream.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\lookups.tab.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\lookups.tab.values.at
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\lookups.tab_i
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\cacheable\caches-jvm\lookups\lookups.tab_i.len
C:\codigoPMDM\tema2\GameShelf\app\build\kotlin\compileDebugUnitTestKotlin\classpath-snapshot\shrunk-classpath-snapshot.bin
C:\codigoPMDM\tema2\GameShelf\app\build\outputs\apk\debug\app-debug.apk
C:\codigoPMDM\tema2\GameShelf\app\build\outputs\apk\debug\output-metadata.json
C:\codigoPMDM\tema2\GameShelf\app\build\outputs\logs\manifest-merger-debug-report.txt
C:\codigoPMDM\tema2\GameShelf\app\build\reports\lint-results-debug.html
C:\codigoPMDM\tema2\GameShelf\app\build\reports\lint-results-debug.sarif
C:\codigoPMDM\tema2\GameShelf\app\build\reports\lint-results-debug.txt
C:\codigoPMDM\tema2\GameShelf\app\build\reports\lint-results-debug.xml
C:\codigoPMDM\tema2\GameShelf\app\build\reports\tests\testDebugUnitTest\index.html
C:\codigoPMDM\tema2\GameShelf\app\build\reports\tests\testDebugUnitTest\9fq_MD8SStg\index.html
C:\codigoPMDM\tema2\GameShelf\app\build\reports\tests\testDebugUnitTest\css\base-style.css
C:\codigoPMDM\tema2\GameShelf\app\build\reports\tests\testDebugUnitTest\css\style.css
C:\codigoPMDM\tema2\GameShelf\app\build\reports\tests\testDebugUnitTest\js\report.js
C:\codigoPMDM\tema2\GameShelf\app\build\test-results\testDebugUnitTest\TEST-com.example.gameshelf.ExampleUnitTest.xml
C:\codigoPMDM\tema2\GameShelf\app\build\test-results\testDebugUnitTest\binary\output-events.bin
C:\codigoPMDM\tema2\GameShelf\app\build\test-results\testDebugUnitTest\binary\results-generic.bin
C:\codigoPMDM\tema2\GameShelf\app\src\androidTest\java\com\example\gameshelf\ExampleInstrumentedTest.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\AndroidManifest.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\MainActivity.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\theme\Color.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\theme\Theme.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\ui\theme\Type.kt
C:\codigoPMDM\tema2\GameShelf\app\src\main\keepRules\rules.keep
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\drawable\ic_launcher_background.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\drawable\ic_launcher_foreground.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-anydpi-v26\ic_launcher.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-anydpi-v26\ic_launcher_round.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-hdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-hdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-mdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-mdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xhdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xhdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xxhdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xxhdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xxxhdpi\ic_launcher.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\mipmap-xxxhdpi\ic_launcher_round.webp
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\values\colors.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\values\strings.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\values\themes.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\xml\backup_rules.xml
C:\codigoPMDM\tema2\GameShelf\app\src\main\res\xml\data_extraction_rules.xml
C:\codigoPMDM\tema2\GameShelf\app\src\test\java\com\example\gameshelf\ExampleUnitTest.kt
C:\codigoPMDM\tema2\GameShelf\build\reports\configuration-cache\1o8soxt4ys0yw3chvl4cmwk1o\3uvgg3zhmtu8ko7nbmvh0qfb8\configuration-cache-report.html
C:\codigoPMDM\tema2\GameShelf\build\reports\configuration-cache\1rsy1kkyb7d48z5dk6fff66k4\5jn46i5gyya5i9b9lnrqz5u6u\configuration-cache-report.html
C:\codigoPMDM\tema2\GameShelf\build\reports\configuration-cache\1rsy1kkyb7d48z5dk6fff66k4\d87k7b8evmobq3t23cgv2yoms\configuration-cache-report.html
C:\codigoPMDM\tema2\GameShelf\build\reports\configuration-cache\21sfizggvd4d4p0sdsmkgky4k\98bg30nedwspimakrrtbtjz4t\configuration-cache-report.html
C:\codigoPMDM\tema2\GameShelf\build\reports\configuration-cache\7uhcb1zf4c11um4eqai458zm4\2sjj9qmtz65mz0pchrq37t5qy\configuration-cache-report.html
C:\codigoPMDM\tema2\GameShelf\build\reports\configuration-cache\b07am6l7znjta6yenbqkfi0fg\3uq6ixclj2sywpic0yw5k3bnu\configuration-cache-report.html
C:\codigoPMDM\tema2\GameShelf\gradle\gradle-daemon-jvm.properties
C:\codigoPMDM\tema2\GameShelf\gradle\libs.versions.toml
C:\codigoPMDM\tema2\GameShelf\gradle\wrapper\gradle-wrapper.jar
C:\codigoPMDM\tema2\GameShelf\gradle\wrapper\gradle-wrapper.properties


**Tool: read**

**Input:**
```json
{
  "path": "C:\\codigoPMDM\\tema2\\GameShelf\\app\\src\\main\\java\\com\\example\\gameshelf\\MainActivity.kt"
}
```

Read file C:\codigoPMDM\tema2\GameShelf\app\src\main\java\com\example\gameshelf\MainActivity.kt, lines 1-47
1: package com.example.gameshelf
2: 
3: import android.os.Bundle
4: import androidx.activity.ComponentActivity
5: import androidx.activity.compose.setContent
6: import androidx.activity.enableEdgeToEdge
7: import androidx.compose.foundation.layout.fillMaxSize
8: import androidx.compose.foundation.layout.padding
9: import androidx.compose.material3.Scaffold
10: import androidx.compose.material3.Text
11: import androidx.compose.runtime.Composable
12: import androidx.compose.ui.Modifier
13: import androidx.compose.ui.tooling.preview.Preview
14: import com.example.gameshelf.ui.theme.GameShelfTheme
15: 
16: class MainActivity : ComponentActivity() {
17:     override fun onCreate(savedInstanceState: Bundle?) {
18:         super.onCreate(savedInstanceState)
19:         enableEdgeToEdge()
20:         setContent {
21:             GameShelfTheme {
22:                 Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
23:                     Greeting(
24:                         name = "Android",
25:                         modifier = Modifier.padding(innerPadding)
26:                     )
27:                 }
28:             }
29:         }
30:     }
31: }
32: 
33: @Composable
34: fun Greeting(name: String, modifier: Modifier = Modifier) {
35:     Text(
36:         text = "Hello $name!",
37:         modifier = modifier
38:     )
39: }
40: 
41: @Preview(showBackground = true)
42: @Composable
43: fun GreetingPreview() {
44:     GameShelfTheme {
45:         Greeting("Android")
46:     }
47: }

---

## Assistant

_Thinking:_

Project is empty template. I'll write ESPECIFICACION.md in Spanish with six sections.

Let me think about content carefully, not inventing features beyond the message. Content given:

- Personal video game library Android app (Kotlin, Compose, Room, DataStore, CSV in res/raw/).
- Profile screen: name, age, platform and favorite genres. Saved in DataStore.
- Library screen: summary, list with status filter and sort from dropdown menu.
- Statistics per genre in bottom sheet, with pure function in ViewModel and Box bars. User programs this by hand: spec only describes it.
- Videojuego entity: nombre, plataforma, género, estado, valoración 1-5.
- DataStore for: profile, chosen sort order, and "juegos_cargados" flag.
- CSV in res/raw/ loaded once into Room.

Ambiguities to mark [PENDIENTE]:
- Exact format/columns of CSV.
- Possible values of estado (e.g., pendiente, jugando, terminado, abandonado).
- Platform list, genre list.
- Whether profile is mandatory before library / first-run flow.
- Sort options (by name, platform, genre, rating?) — not specified.
- Navigation mechanism (Navigation Compose? not specified, and deps need approval).
- Whether sorting can be ascending/descending.
- Behavior when no profile: [PENDIENTE].
- Summary content? "resumen" unspecified — mark pending details? Could say resumen = counts, but that's inventing. Mark [PENDIENTE] what summary shows.
- Statistics: count per genre presumably; mark [PENDIENTE] whether count or average rating.

Note AGENTS.md says don't add dependencies without asking. So navigation library choice = PENDIENTE.

Data model section: Room entities with fields and types. Entity Videojuego: id (Long, PK autogenerated)? The message didn't mention id, but Room requires a primary key. I can include id and mark it as technical need, noting it's not in the user's list. That's reasonable and not a "feature". I'll say `id: Long` clave primaria autogenerada (necesaria para Room; no se muestra en la interfaz). Should I mark [PENDIENTE]? It's fine, explain it's technical. Maybe flag "valoracion de 1 a 5 → Int". Estado: could be String or enum. I'd propose enum EstadoJuego (PENDIENTE, JUGANDO, TERMINADO, ABANDONADO) marked [PENDIENTE] values. Or store as String with TypeConverter. Keep simple: estado: String validado contra un conjunto cerrado [PENDIENTE valores exactos]. Actually with Room, enums need converters. To avoid inventing, I'll describe estado as String with set of values pending, noting if enum is used a converter is needed.

Also one conceptual thing: value in the CSV → Room insert once. The flag "juegos_cargados" in DataStore ensures only once. Need to describe flow: if flag false → read CSV → insert → set flag true.

Section 4: what is stored where and why:
- Room: Videojuego rows (persistent, queryable).
- DataStore: profile fields (name, age, platform, favorite genres), chosen sort order, juegos_cargados boolean. Why: small single-value preferences, survive restarts, not relational data.
- Fichero res/raw/: seed data read-only, source for initial load, never written.
- Nada (en memoria): filter by status, statistic computation, UI state (loading/error), selected bottom sheet.

Section 5 screens and navigation:
- Perfil: fields, save, validation? [PENDIENTE] age range. Favorite genres multi-select [PENDIENTE selection mechanism].
- Biblioteca: summary, filter chips/dropdown for status, sort dropdown, list items show name, platform, genre, status, rating; button/action to open statistics bottom sheet (ModalBottomSheet), navigation to profile.
- Navegación: [PENDIENTE] mechanism; two screens via top bar/menu. First start: app opens ... [PENDIENTE] if profile empty, maybe profile screen. Mark pending.

Section 6: acceptance criteria table with "Qué haces" | "Qué debe pasar". Include ~12-15 rows: first launch loads CSV once, second launch doesn't duplicate, profile persists across restart, validation, filter, sort persists, statistics matches data, empty library, etc.

Write in Spanish. No code files else. Only create ESPECIFICACION.md at root.

Format: nice markdown. Keep no invented functionality. Let me write.

Length: moderately detailed but not bloated. Perhaps 150-200 lines.

Regarding "resumen" — I'll define as [PENDIENTE] qué datos exactos muestra (p. ej. total de juegos y reparto por estado) — careful: mentioning example is fine if labeled pending.

Section 3 table for entity fields: campo, tipo Kotlin, tipo Room/SQLite, notas.

Let me draft:

# ESPECIFICACIÓN — GameShelf

Intro line maybe. Six sections only, as required. I'll add a short header line but not extra sections. Maybe a "Estado del documento" line? Better keep just the six sections to respect "El fichero tiene seis secciones, en este orden". A title plus six numbered sections.

1. Descripción
2. Funcionalidades
3. Modelo de datos
4. Qué se guarda en cada sitio y por qué
5. Pantallas
6. Criterios de aceptación

Section 3:

### Entidad `Videojuego`
Table:

| Campo | Tipo Kotlin | Columna Room | Notas |
| id | Long | id INTEGER PK autoGenerate | Necesario para Room; no visible en la interfaz |
| nombre | String | nombre TEXT NOT NULL | |
| plataforma | String | plataforma TEXT NOT NULL | [PENDIENTE] lista cerrada |
| genero | String | genero TEXT NOT NULL | [PENDIENTE] lista cerrada |
| estado | String | estado TEXT NOT NULL | Valores [PENDIENTE] |
| valoracion | Int | valoracion INTEGER NOT NULL | 1..5 |

Only one entity per message. Statistics computed, no extra tables. Note: no additional entities; stats derived.

DataStore keys: perfil (nombre, edad, plataforma, generos_favoritos as Set<String>), orden (String), juegos_cargados (Boolean). Preferences DataStore vs Proto [PENDIENTE] — mention as pending.

Section 4 table: Dato | Dónde | Por qué.

Section 5 subsections: 5.1 Perfil, 5.2 Biblioteca, 5.3 Hoja de estadísticas, 5.4 Navegación.

Section 6 table.

Also mention texts in strings.xml? That's a project rule from AGENTS.md, could be included as acceptance criterion, but not from message... It's a project norm, safe to include as a criterion? The user said don't invent features. A criterion about strings.xml isn't a feature; it's implementation norm. Could include lightly in section 5 or criteria: "Todos los textos visibles provienen de strings.xml". That aligns with AGENTS.md. Fine.

Also mention pure function in ViewModel for stats: describe signature conceptually, e.g. `fun estadisticasPorGenero(juegos: List<Videojuego>): List<EstadisticaGenero>` marked as user-implemented, no code. The spec describes only. Include that it doesn't touch Room/DataStore, deterministic, testable. Bars with Box: width proportional to max count, label genre and value. Careful not to over-specify invented UI details — describing bars with Box is given ("barras con Box"). Proportional width is a reasonable description but might be inventing. I'll say "cada barra se dibuja con un Box cuyo tamaño representa el valor" and mark exact scale as [PENDIENTE]? Better: mention "La escala y el color exactos: [PENDIENTE]". Keep.

Order dropdown: options [PENDIENTE]. Persisted in DataStore. Filter by status: not persisted (in memory) — is that decided? Message says DataStore for: profile, order, flag. So filter not persisted — can state "no se guarda; se reinicia al abrir" but that's an inference from the explicit list. It's fair: only these three stored in DataStore. I'll state filter lives in UI state and isn't persisted, since DataStore list is exhaustive. Good.

Age type: Int.

Let me also handle CSV: file name in res/raw/ [PENDIENTE nombre exacto], columns [PENDIENTE], encoding UTF-8, separator comma presumably [PENDIENTE]. Not storing CSV copy elsewhere. The load uses the flag; if CSV changes with an app update, no reload — mention? That's a consequence; maybe note as [PENDIENTE] comportamiento ante actualización del CSV. Good, genuinely ambiguous.

Write file now.

El proyecto sigue siendo la plantilla inicial, así que la especificación parte solo de lo que indicas. La escribo:

**Tool: write**

**Input:**
```json
{
  "path": "C:\\codigoPMDM\\tema2\\GameShelf\\ESPECIFICACION.md",
  "content": "# ESPECIFICACIÓN — GameShelf\n\n## 1. Descripción\n\nGameShelf es una aplicación Android de biblioteca personal de videojuegos. Está pensada para una\npersona que quiere tener en un solo sitio los juegos que posee o sigue, saber en qué estado está\ncada uno, cómo los valora y qué peso tiene cada género en su colección.\n\nLa app se construye con Kotlin y Jetpack Compose, guarda los videojuegos en Room, las preferencias\nen DataStore y trae un catálogo inicial en un CSV dentro de `res/raw/`, que se vuelca en Room una\nsola vez.\n\nEl usuario dispone de dos pantallas: **Perfil**, donde declara quién es y qué le gusta, y\n**Biblioteca**, donde consulta y filtra sus juegos y abre unas estadísticas por género.\n\n## 2. Funcionalidades\n\n1. **Perfil del usuario.** Formulario con nombre, edad, plataforma y géneros favoritos. Se guarda en\n   DataStore y se recupera al volver a abrir la app.\n2. **Carga inicial del catálogo.** Al arrancar, si el catálogo aún no se ha cargado, se lee el CSV de\n   `res/raw/` y se insertan sus videojuegos en Room. La marca `juegos_cargados` de DataStore impide\n   que la carga se repita.\n3. **Listado de la biblioteca.** La pantalla de biblioteca muestra un resumen y la lista de\n   videojuegos con nombre, plataforma, género, estado y valoración.\n4. **Filtro por estado.** La lista se puede restringir a los juegos de un estado concreto.\n5. **Orden de la lista.** Un menú desplegable permite elegir el criterio de orden. La elección se\n   guarda en DataStore y se restaura en la siguiente sesión.\n6. **Estadísticas por género.** Una hoja inferior muestra, para cada género, cuánto pesa en la\n   biblioteca mediante barras dibujadas con `Box`. El cálculo lo hace una función pura en el\n   ViewModel, que recibe la lista de videojuegos y devuelve los datos por género.\n7. **Persistencia del perfil y del orden.** Perfil y criterio de orden sobreviven al cierre de la app.\n\nLas funcionalidades 1 a 5 y 7 se especifican aquí para su implementación; la 6 (estadísticas) la\nprograma el autor a mano y en este documento solo se describe su comportamiento esperado.\n\n## 3. Modelo de datos\n\n### 3.1 Entidad de Room: `Videojuego`\n\n| Campo        | Tipo Kotlin | Columna Room                        | Notas                                                       |\n|--------------|-------------|-------------------------------------|-------------------------------------------------------------|\n| `id`         | `Long`      | `id INTEGER PRIMARY KEY AUTOINCREMENT` | Clave primaria necesaria para Room; no se muestra en la interfaz |\n| `nombre`     | `String`    | `nombre TEXT NOT NULL`              | Nombre del videojuego                                       |\n| `plataforma` | `String`    | `plataforma TEXT NOT NULL`          | Plataforma del juego. Valores admitidos: [PENDIENTE]        |\n| `genero`     | `String`    | `genero TEXT NOT NULL`              | Género del juego. Valores admitidos: [PENDIENTE]            |\n| `estado`     | `String`    | `estado TEXT NOT NULL`              | Estado de la colección. Valores admitidos: [PENDIENTE]      |\n| `valoracion` | `Int`       | `valoracion INTEGER NOT NULL`       | Entero de 1 a 5                                             |\n\nNotas sobre la entidad:\n\n- `estado` se describe como texto para no fijar aún si se implementa como `String` o como `enum`\n  con `TypeConverter`. En ambos casos el conjunto de valores es cerrado: [PENDIENTE] valores exactos\n  (por ejemplo, si el estado distingue entre pendiente, jugando, terminado y abandonado).\n- `valoracion` se valida en el rango 1–5; la especificación del rango es 1 a 5 inclusive.\n- No se definen más entidades. Las estadísticas por género no se almacenan: se calculan a partir de\n  los `Videojuego` existentes.\n\n### 3.2 DAO\n\nSe necesita un DAO de Room con las operaciones mínimas para el funcionamiento descrito:\n\n- Insertar una lista de videojuegos (carga inicial del CSV).\n- Observar todos los videojuegos (lista de la biblioteca y estadísticas).\n\nLas consultas de filtrado y orden pueden resolverse en la capa de UI/ViewModel sobre la lista\nobservada; el detalle de si el filtro y el orden se aplican en SQL o en memoria es [PENDIENTE].\n\n### 3.3 Claves de DataStore\n\n| Clave / dato         | Tipo                     | Uso                                             |\n|----------------------|--------------------------|-------------------------------------------------|\n| `nombre`             | `String`                 | Nombre del usuario en el perfil                 |\n| `edad`               | `Int`                    | Edad del usuario en el perfil                   |\n| `plataforma`         | `String`                 | Plataforma habitual del usuario                 |\n| `generos_favoritos`  | `Set<String>`            | Géneros favoritos del usuario                   |\n| `orden`              | `String`                 | Criterio de orden elegido en la biblioteca      |\n| `juegos_cargados`    | `Boolean`                | `true` si el CSV ya se volcó en Room            |\n\nSi se usa Preferences DataStore o Proto DataStore es [PENDIENTE]; la tabla anterior describe los\ndatos, no su codificación.\n\n## 4. Qué se guarda en cada sitio y por qué\n\n| Dato                                                        | Dónde se guarda        | Por qué                                                                                      |\n|-------------------------------------------------------------|------------------------|----------------------------------------------------------------------------------------------|\n| Videojuegos (nombre, plataforma, género, estado, valoración) | Room                   | Son muchos registros con estructura fija; Room permite consultarlos y observarlos como lista. |\n| Nombre, edad, plataforma y géneros favoritos del usuario    | DataStore              | Es un perfil pequeño de valores sueltos que debe sobrevivir al cierre de la app.              |\n| Orden elegido en la biblioteca                              | DataStore              | Es una preferencia de una sola elección que debe restaurarse en la siguiente sesión.          |\n| Indicador `juegos_cargados`                                 | DataStore              | Marca de un solo valor que impide volver a volcar el CSV en cada arranque.                    |\n| Catálogo inicial de videojuegos                             | `res/raw/*.csv`        | Es la fuente de datos de arranque, de solo lectura, empaquetada con la app.                   |\n| Filtro por estado activo                                    | Nada (estado de UI)    | No forma parte de los datos que la app debe recordar; se elige en cada sesión.                |\n| Estadísticas por género                                     | Nada (cálculo en vivo) | Se derivan de la lista de Room con una función pura; guardarlas duplicaría información.       |\n\nEl CSV no se copia ni se modifica: se lee desde `res/raw/` y solo se usa para la carga inicial.\nNombre exacto del fichero, columnas, separador y codificación: [PENDIENTE]. Qué ocurre si el CSV\ncambia en una actualización de la app y `juegos_cargados` ya es `true`: [PENDIENTE].\n\n## 5. Pantallas\n\n### 5.1 Pantalla de Perfil\n\nContiene un formulario con:\n\n- **Nombre**: campo de texto.\n- **Edad**: campo numérico.\n- **Plataforma**: selección de una plataforma.\n- **Géneros favoritos**: selección de uno o varios géneros.\n- **Acción de guardar**: escribe los cuatro datos en DataStore.\n\nComportamiento:\n\n- Al abrir la pantalla se cargan los valores ya guardados, si existen.\n- Valores admitidos de plataformas y géneros: [PENDIENTE].\n- Cómo se seleccionan los géneros favoritos (chips, casillas, etc.): [PENDIENTE].\n- Validación de los campos y rango de edad: [PENDIENTE].\n- Qué se muestra la primera vez, cuando el perfil está vacío: [PENDIENTE].\n\n### 5.2 Pantalla de Biblioteca\n\nContiene:\n\n- **Resumen** de la colección en la parte superior. Qué cifras muestra exactamente: [PENDIENTE].\n- **Filtro por estado**: permite mostrar todos los juegos o solo los de un estado.\n- **Menú desplegable de orden**: elige el criterio de orden de la lista. Opciones disponibles y si\n  hay orden ascendente/descendente: [PENDIENTE].\n- **Lista de videojuegos**: cada elemento muestra nombre, plataforma, género, estado y valoración.\n- **Hoja inferior de estadísticas**: se abre desde la propia pantalla; ver 5.3.\n\nComportamiento:\n\n- El orden elegido se escribe en DataStore y se vuelve a aplicar al abrir la app.\n- El filtro por estado no se persiste.\n- Estado vacío de la lista (sin juegos o sin resultados para el filtro): [PENDIENTE] el texto o la\n  ilustración que se muestra.\n\n### 5.3 Hoja inferior de estadísticas\n\n- Se abre desde la pantalla de Biblioteca como hoja inferior.\n- Muestra una entrada por género presente en la biblioteca.\n- Cada género se representa con una barra dibujada con `Box`; el tamaño de la barra representa el\n  valor del género.\n- Los datos salen de una función pura del ViewModel, que recibe la lista de videojuegos y devuelve\n  el resultado por género. La función no accede a Room ni a DataStore, no tiene efectos secundarios\n  y puede probarse con una lista en memoria.\n- Qué mide cada barra (número de juegos, valoración media u otra métrica): [PENDIENTE].\n- Escala, colores y orden de las barras: [PENDIENTE].\n\n### 5.4 Navegación entre pantallas\n\n- Existen dos destinos: Perfil y Biblioteca.\n- Desde Biblioteca se puede ir a Perfil; desde Perfil se puede volver a Biblioteca.\n- Las estadísticas no son un destino aparte: se muestran como hoja inferior sobre Biblioteca.\n- El mecanismo de navegación (Navigation Compose, estado propio, etc.): [PENDIENTE], ya que\n  implicaría valorar una dependencia nueva.\n- Pantalla que se muestra al arrancar y si el perfil vacío obliga a pasar por Perfil: [PENDIENTE].\n\n## 6. Criterios de aceptación\n\n| Qué haces                                                                 | Qué debe pasar                                                                                                                       |\n|---------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------|\n| Abres la app por primera vez con el CSV en `res/raw/`.                     | Los videojuegos del CSV aparecen en la biblioteca y `juegos_cargados` queda en `true` en DataStore.                                  |\n| Cierras y vuelves a abrir la app.                                         | La biblioteca conserva los mismos juegos y no se duplican: el CSV no se vuelve a insertar.                                           |\n| Rellenas nombre, edad, plataforma y géneros favoritos y guardas.          | Los datos quedan en DataStore.                                                                                                       |\n| Cierras la app y vuelves a abrir Perfil.                                  | El formulario muestra los valores guardados anteriormente.                                                                           |\n| Eliges un orden en el menú desplegable de la biblioteca.                  | La lista se reordena según ese criterio.                                                                                             |\n| Cierras la app y vuelves a abrir la biblioteca.                           | El orden elegido sigue aplicado y el menú desplegable lo refleja.                                                                    |\n| Seleccionas un estado en el filtro.                                       | Solo se muestran los juegos de ese estado.                                                                                           |\n| Eliges «todos» en el filtro.                                              | Se vuelven a mostrar todos los juegos.                                                                                               |\n| Cierras y vuelves a abrir la app con un filtro aplicado.                  | El filtro vuelve a su valor inicial; no se ha persistido.                                                                            |\n| Abres la hoja de estadísticas.                                            | Aparece una entrada por cada género de la biblioteca, con su barra `Box` y el valor correspondiente.                                 |\n| Comparas las estadísticas con la lista de juegos.                         | Los valores por género coinciden con los juegos existentes; la función pura devuelve el mismo resultado para la misma entrada.       |\n| Introduces una valoración fuera de 1–5 (desde datos o validación).        | La app no guarda ese valor como válido; se respeta el rango 1–5.                                                                     |\n| La biblioteca no tiene juegos o el filtro no encuentra ninguno.           | La pantalla no falla y muestra el estado vacío definido.                                                                             |\n| Navegas de Biblioteca a Perfil y vuelves.                                 | Se llega a la pantalla correcta y la biblioteca conserva su estado de filtro y orden dentro de la sesión.                            |\n| Revisas cualquier texto visible de la interfaz.                           | Proviene de `strings.xml`; no hay literales de texto en el código.                                                                   |\n| Compilas el proyecto con `.\\gradlew.bat :app:assembleDebug`.               | La compilación termina sin errores.                                                                                                  |\n"
}
```

Created file successfully: ESPECIFICACION.md

---

## Assistant

_Thinking:_

Verify quickly the file exists and section order. Fine. Summarize in Spanish, listing pending items.

Creado `C:\codigoPMDM\tema2\GameShelf\ESPECIFICACION.md` con las seis secciones pedidas y en ese orden: Descripción, Funcionalidades (numeradas), Modelo de datos, Qué se guarda y por qué, Pantallas y Criterios de aceptación.

Decisiones de redacción:

- **Solo lo indicado**: no he añadido pantallas, campos, botones ni flujos que no estuvieran en tu mensaje. La tabla de criterios se limita a consecuencias directas de lo que describes.
- **Estadísticas**: descritas como hoja inferior con barras `Box` y función pura en el ViewModel, sin imponer métrica, escala ni colores; queda claro que las implementas tú.
- **Modelo**: la entidad `Videojuego` con sus cinco campos, más `id` como clave primaria técnica de Room (indicado como no visible). No se inventan entidades ni tablas de estadísticas.
- **DataStore**: las tres cosas que mencionas (perfil, orden y `juegos_cargados`), con las claves desglosadas. El filtro por estado figura explícitamente como estado de UI que no se persiste.

Marcados `[PENDIENTE]` los puntos ambiguos:

- Valores exactos de estado, plataformas y géneros.
- Nombre, columnas, separador y codificación del CSV, y qué pasa si cambia tras una actualización.
- Contenido exacto del resumen de la biblioteca y del estado vacío.
- Opciones de orden y si hay ascendente/descendente.
- Validación del perfil (rango de edad, selección de géneros favoritos, primer arranque).
- Métrica, escala y colores de las barras.
- Mecanismo de navegación (implicaría valorar una dependencia nueva) y pantalla inicial.
- Preferences vs Proto DataStore, y si filtro/orden se resuelven en SQL o en memoria.
