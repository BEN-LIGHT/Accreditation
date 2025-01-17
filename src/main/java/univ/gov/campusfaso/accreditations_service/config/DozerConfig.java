package univ.gov.campusfaso.accreditations_service.config;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;
import com.github.dozermapper.core.loader.api.BeanMappingBuilder;
import com.github.dozermapper.core.loader.api.TypeMappingOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import univ.gov.campusfaso.accreditations_service.dao.entity.TechTables;
import univ.gov.campusfaso.accreditations_service.dto.TechTablesDto;

/**
 * Classe de mapping des objets.
 *
 * @author yigalpen
 * @version 1.0.0
 * @since 14/07/2020
 */
@Configuration
public class DozerConfig {

    private final BeanMappingBuilder builder = new BeanMappingBuilder() {
        @Override
        protected void configure() {
            mapping(TechTablesDto.class, TechTables.class, TypeMappingOptions.mapNull(false));

            /*mapping(UserDTO.class, User.class, TypeMappingOptions.mapNull(false))
                    .fields("idCandidat", "candidat.idCandidat");*/
        }
    };

    /**
     * builds the dozer mapper.
     *
     * @return Mapper
     */
    @Bean
    public Mapper buildDozerMapper() {
        return DozerBeanMapperBuilder.create()
                .withMappingBuilder(builder)
                .build();
    }
}
